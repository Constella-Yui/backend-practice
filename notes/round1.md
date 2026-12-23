# R1 语法基础（3.1.1 ~ 3.1.7）

日期：2026-12-23
内容：程序结构、基本类型、字面量、运算符、类型转换、流程控制、数组
代码：`src/syntax/r1/`（`Ex1`、`Ex2`、`Ex3`、`YangHui`）

---

## 一、Ex1　字面量、移位、类型转换

原题 6 行输出：`8 / 1 / -128 / 2147483647 / -56 / B`

| 表达式 | 输出 | 要点 |
|---|---|---|
| `int a = 010;` | `8` | 以 `0` 开头的整数字面量是八进制；`0x` 十六进制、`0b` 二进制 |
| `int b = 1 << 32;` | `1` | `int` 移位距离只看低 5 位（`distance & 0x1f`，即对 32 取余），`32 & 31 = 0`，等价于 `1 << 0`；`long` 看低 6 位（`& 0x3f`）。C++ 中移位 ≥ 位宽是 UB，Java 有明确定义 |
| `byte c = 100; c += 28;` | `-128` | `c += 28` 等价于 `c = (byte)(c + 28)`，复合赋值自带隐式窄化；100 + 28 = 128 超出 byte 范围 [-128, 127]，回绕成 -128 |
| `int d = (int) 1e20;` | `2147483647` | `1e20` 是 double 字面量；浮点转整数是**饱和**而不是回绕：超出范围取目标类型 MAX/MIN，`NaN` 转 0，`±Infinity` 转 MIN/MAX |
| `byte e = (byte) 200;` | `-56` | 强转取低 8 位 `0xC8`，按有符号 byte 读：`200 - 256 = -56` |
| `char f = 'A' + 1;` | `B` | `'A'` 是 char（UTF-16 码元，编码值 65），`'A' + 1` 提升为 int 66；它是**编译期常量**且在 char 范围内，才允许不加强转赋给 char；`println(char)` 打印字符 B |

补充：

- `c = c + 28;` 编译失败（int 不能赋给 byte），`c += 28;` 能编译过，正是考点。
- `System.out.println('A' + 1);` 走 int 重载，打印 `66`；非常量表达式赋给 char 需要 `(char)` 强转。
- Java 的 char 是 UTF-16 码元，"ASCII" 说法不严谨；只是 `'A'~'Z'` 与 ASCII 编码值一致，这里恰好是 65。

## 二、Ex2　找错

### 编译错误（4 处）

| 位置 | 原因 |
|---|---|
| `static void inc()` 中的 `x++` | 静态方法没有 `this`，不能直接访问实例字段/实例方法（`x` 是实例字段）。修正：改成实例方法 / `x` 改 static / 传入实例 |
| `if (flag)`，`flag` 是 int | int 不能转 boolean，boolean 不参与任何数值转换，`(boolean) flag` 同样非法 |
| `do { ... } while (count > 0)` 缺分号 | 语法错误，javac 最先报这个，会挡住后面的错误 |
| `int local;` 直接 `println(local)` | 局部变量没有默认值，使用前必须明确赋值；成员变量/静态变量才有默认值（`0` / `false` / `null`） |

### 非编译错误（逻辑 / 设计问题）

- `private int x = 1;` **不是错误**：private 是封装，与字段是基本类型还是引用类型无关；实例字段通常都应私有，通过方法暴露。原题故意把它设为实例字段，用来制造第 1 个编译错误。
- `case 1` / `case 2` 缺 `break`：能编译，属于逻辑问题。贯穿（fall-through）导致 `check(1)` 打印 `Mon Tue Wed`；补 break 后只打印 `Mon`。
- `do-while` 后必须有分号；且 do-while **至少执行一次**：`count` 初值 0，执行 `count--` 后变 -1，条件不成立退出。想条件不满足就不执行应改用 `while`。
- 修正后 `new Ex2().check(1)` 输出：

  ```text
  Mon
  ok
  ```

## 三、Ex3　数组工具 API

原题 6 行输出：`[1, 2, 3] / [3, 1, 2, 0, 0] / 1 / false / [[1], [1, 2], [1, 2, 3]] / 3 2`

- `Arrays.toString(b)` → `[1, 2, 3]`：排序后输出，逗号后带空格。
- `Arrays.copyOf(b, 5)` → `[3, 1, 2, 0, 0]`：
  - `copyOf` 在 `sort` 之前执行，复制的是当时的值 `{3,1,2}`；`int[]` 是值拷贝，之后 `sort(b)` 不影响 `c`；
  - 新长度 > 原长度：补默认值（int 补 0，引用补 null，boolean 补 false）；
  - 新长度 < 原长度：截断，只取前 `newLength` 个；
  - 新长度为负：抛 `NegativeArraySizeException`。
- `Arrays.binarySearch(b, 2)` → `1`：要求数组**已排序**，否则结果未定义；找不到时返回 `-(插入点) - 1`。
- `Arrays.equals(b, c)` → `false`：长度不同直接不等。
- `Arrays.deepToString(e)` → `[[1], [1, 2], [1, 2, 3]]`：嵌套数组必须用 deepToString（普通 toString 打印对象地址）。
- `e.length + " " + e[1].length` → `3 2`：不规则二维数组每行长度可以不同。

## 四、YangHui　杨辉三角（编程题）

- 不规则数组：先 `int[][] ans = new int[n][];`，再每行 `ans[i] = new int[i + 1];`。
- 首尾赋 1，中间 `ans[i][j] = ans[i - 1][j] + ans[i - 1][j - 1]`；第 0、1 行内层循环不执行。
- 边界：`n <= 0` 返回长度为 0 的数组（`new int[0][]` 更惯用，`new int[0][0]` 也合法）。
- 第一版问题：缺 `n <= 0` 保护导致 `n = -1` 抛 `NegativeArraySizeException`；`main` 输出方式不符合要求（应 `deepToString(generate(5))`）。
- 修正后实测：`[[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]`，`n = 0 / -1` 返回长度 0。

## 五、口述题　数组协变 vs 泛型不变

```java
Object[] arr = new String[1];
arr[0] = 1;   // 编译通过，运行时抛 ArrayStoreException: java.lang.Integer
```

- **为什么能编译**：编译器只看 `arr` 的静态类型 `Object[]`；`1` 自动装箱成 `Integer`（`Object` 的子类），放入 `Object[]` 合法。
- **为什么运行时炸**：`new String[1]` 的真实对象是 `String[]`（`arr.getClass()` 输出 `[Ljava.lang.String;`）。JVM 每次往引用数组存元素时做运行时存储检查：值的实际类型必须是组件类型的实例，`Integer` 不是 `String` → 抛 `ArrayStoreException`。
- **数组协变**：`S <: T ⇒ S[] <: T[]`，所以 `String[]` 可以赋给 `Object[]`。协变破坏类型安全，数组靠**运行时检查**兜底，把错误推迟到运行时。只有引用类型数组协变，`Object[] a = new int[1];` 编译错误。
- **泛型不协变**：`List<Object> lo = new ArrayList<String>();` 编译错误。因为泛型**擦除**，运行时 `List<String>` 与 `List<Object>` 都是 `List`，对象不保留元素类型，做不了数组那种运行时检查，只能编译期禁止。

| | 协变？ | 检查时机 | 失败表现 |
|---|---|---|---|
| 数组 | 协变 | 写入时运行时检查（保留组件类型） | `ArrayStoreException` |
| 泛型 | 不协变 | 编译期检查（类型擦除） | 编译错误 |

**面试三句话版**：能编译，但运行时 `arr[0] = 1` 抛 `ArrayStoreException`。数组协变指 `String[]` 是 `Object[]` 的子类型，赋值合法，但运行时 JVM 会检查真实数组组件类型是 `String`，`Integer` 不匹配就抛异常。泛型不协变指 `List<String>` 不能赋给 `List<Object>`，因为擦除后运行时拿不到元素类型、做不了这种检查，只能在编译期禁止。

## 六、本轮错题回顾

- **Ex1**：抄题漏了 `c += 28;`；`1 << 32`、`(int) 1e20` 两空不会 → 记住「移位距离取模位宽」「浮点转整饱和，NaN→0」。
- **Ex2**：把「缺 break」「private 基本类型字段」误判为编译错误 → 分清编译错误与逻辑问题；private 是封装，和类型无关。
- **Ex3**：全对；注意 `deepToString` 输出逗号后带空格。
- **Ex5**：数组协变靠运行时 `ArrayStoreException` 兜底，泛型擦除只能在编译期禁止 → 已整理到第五节。

## 复盘检查

- [ ] 能不看文档把以上知识点讲清楚
- [ ] 能 1 分钟内手写杨辉三角（不规则数组）
- [ ] 能用三句话答出「数组协变、泛型不协变」
