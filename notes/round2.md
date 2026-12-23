# R2 String、包装类、参数传递、IO 速查与命名规范（3.1.8 ~ 3.1.12）

日期：2026-12-23
内容：String 不可变与常量池、包装类缓存与拆箱、方法参数传递与重载、快速 IO、命名规范
代码：`src/syntax/r2/`（`Ex1`、`Ex2`、`Ex3`、`Ex4`、`FastSum`）

---

## 一、Ex1　String 常量池、常量折叠、不可变

原题 9 行输出：`true / false / true / true / true / false / hello / ello / 2`

| 代码 | 输出 | 要点 |
|---|---|---|
| `s1 == s2`（都是 `"abc"` 字面量） | `true` | 同一常量池对象 |
| `s1 == s3`（`s3 = new String("abc")`） | `false` | `s3` 指向堆上新建对象；`"abc"` 本身仍在池中 |
| `s1 == s3.intern()` | `true` | `intern()` 返回常量池中 `"abc"` 的引用 |
| `s1.equals(s3)` | `true` | `equals` 比内容 |
| `b == c`（`final String a = "a"; String b = a + "b"; String c = "ab";`） | `true` | **`a` 是编译期常量**（final + 常量表达式），`a + "b"` 被折叠成常量池里的 `"ab"`，与 `c` 是同一个对象 |
| `e == c`（`String d = new String("a"); String e = d + "b";`） | `false` | `d` 不是常量变量，`d + "b"` 运行期由 StringBuilder 拼接，堆上新对象 ≠ 常量池引用 |
| `x.toUpperCase(); x.replace("l","L");` 后打印 `x` | `hello` | String 不可变，返回新对象，原对象不变；不接收返回值等于没调用 |
| `x.substring(1, 5)` | `ello` | 左闭右开 |
| `x.indexOf("l")` | `2` | 首次出现下标 |

**常量折叠的条件**：编译期能确定——`final` 修饰 + 初始化表达式是字面量/常量表达式（基本类型或 String）。`new` 出来的、非 final 的变量、方法返回值都不能折叠；`final String d = new String("a")` 也不是常量变量。

**错题记录**：曾把 `b == c` 判成 `false`，误以为 `final String a="a"` 不参与折叠 → 记住「final 常量变量 + 常量表达式 = 编译期折叠」。

## 二、Ex2　包装类缓存、拆箱与比较

原题前 7 行输出：`true / false / true / true / false / true / true`，最后一行（`x == 0`，x 为 null）抛 `NullPointerException`（拆箱 `x.intValue()`）。

| 代码 | 输出 | 说明 |
|---|---|---|
| `Integer a=127,b=127; a==b` | `true` | 缓存 [-128,127]，`Integer.valueOf` 返回同一对象 |
| `Integer c=128,d=128; c==d` | `false` | 超出缓存，各自 new，`==` 比引用 |
| `c.equals(d)` | `true` | 比值 |
| `Long l1=127L,l2=127L; l1==l2` | `true` | `Long` 也有缓存 |
| `l1.equals(127)` | `false` | **不是缓存问题**：`127` 装箱成 `Integer`，`Long.equals` 要求参数是 `Long`，`Integer` 直接返回 false（类型不同）。`l1 == 127` 才是 `true`（拆箱比数值） |
| `Integer m=1,n=2,o=3; o == m + n` | `true` | `m + n` 先拆箱成 int 算术得 3，`o` 拆箱为 3，比数值；与缓存无关 |
| `c == 128` | `true` | 包装类与基本类型比较：**c 先拆箱**为 int 128，数值相等 |
| `Integer x=null; x == 0` | 运行时 **NPE** | `0` 是 int，迫使 x 拆箱；`x == null` 才安全（引用比较，不拆箱） |

**两条规则**：

- `包装类 == 包装类`：比**引用**；缓存范围内同一对象才 true；比数值用 `equals`。
- `包装类 == 基本类型`：包装类先**拆箱**比数值；null 会 NPE。

**错题记录**：
- 曾把 `c == 128` 判成 false（误以为"128 会新建对象"）→ 包装类与基本类型比较会拆箱，不新建对象。
- `o == m + n` 理由写成"缓存范围"→ 真正原因是**拆箱后做 int 算术**。
- `l1.equals(127)` 理由写成"不同缓存"→ 真正原因是 `Long.equals` 做类型判断（Integer ≠ Long）。
- `x == 0` 不会自动 null 安全，要 `x == null`。

## 三、Ex3　String 与包装类 6 个坑

| 编号 | 分类 | 原因 | 修正 |
|---|---|---|---|
| ① `name.equals("admin")`，`name=null` | **运行时异常 NPE** | String 不是包装类，**不是拆箱**：对 null 引用调用实例方法 | 常量放前面：`"admin".equals(name)`（null 时返回 false）或 `Objects.equals` |
| ② `"2026.12.23".split(".")` | **逻辑错误** | `split` 参数是正则，`.` 匹配任意字符，全部切掉、尾部空串丢弃 → 长度 **0** | `split("\\.")` → `[2026, 12, 23]` |
| ③ `s.toUpperCase();` 不接收返回值 | **逻辑错误** | String 不可变，返回值被丢弃，打印仍是 `hello` | `s = s.toUpperCase();` → `HELLO` |
| ④ `int r = retry;`，`retry=null` | **运行时异常 NPE** | 这才是**自动拆箱 NPE**（`Integer.intValue()`） | 保证非 null 或用包装类比较 |
| ⑤ `Integer a=128,b=128; a == b` | **逻辑错误** | 超出缓存，比引用 → false | `a.equals(b)` → true |
| ⑥ `"total=" + 1 + 2` | **逻辑错误** | `+` 左结合：先 `"total=" + 1` 得 `"total=1"`，再 `+ 2` 得 `"total=12"` | `"total=" + (1 + 2)` → `total=3` |

**注意**：6 处里**没有编译错误**——①④ 是运行时异常，②③⑤⑥ 是结果不符预期。

**错题记录**：
- ① 误写成"null 拆箱 NPE"→ String 是引用类型，对 null 调用方法是 NPE，不是拆箱；只有 ④ 才是拆箱。
- ② `split(".")` 误以为输出 3 → 正则 `.` 匹配任意字符，输出 0；需要 `"\\."`。正则特殊字符 `. * + ? ^ $ | ( ) [ ] { } \` 都要转义。
- ③ 返回值没接住；⑤ 包装类比值用 equals；⑥ 字符串拼接与 `+` 左结合。

## 四、Ex4　参数传递、重载、可变参数

原题 9 行输出：`1 2` / `a!` / `hello` / `int` / `Integer` / `int` / `0` / `6` / `9`

| 代码 | 输出 | 说明 |
|---|---|---|
| `swap(x, y)` | `1 2` | 基本类型参数传**值的副本**，方法内交换的是形参，和实参无关（**不是**"引用的副本"） |
| `append(sb)` 后打印 | `a!` | 传引用副本，与实参指向同一 StringBuilder，可修改**对象内容** |
| `reassign(sb)` | 仍是 `a!` | 只是让副本指向新对象，**无法改变外部引用的指向** |
| `change(s)` | `hello` | Java 只有值传递：`s = s + "world"` 让副本指向新 String，外层引用不变。根本原因是值传递，不是"String 不可变"（可变对象 reassign 也同样无效） |
| `f(1)` | `int` | `1` 是 int，精确匹配 `f(int)` |
| `f(Integer.valueOf(1))` | `Integer` | 实参静态类型就是 `Integer`，精确匹配 `f(Integer)`（无需拆箱/装箱） |
| `f((short) 1)` | `int` | 重载决议第一阶段：允许基本类型**宽化**（不装箱），short→int 与 short→long 都适用，选更具体的 `int`；`f(Integer)` 需装箱不参与此阶段 |
| `sum()` | `0` | 可变参数空数组 |
| `sum(1, 2, 3)` | `6` | 可变参数是数组 |
| `sum(new int[]{4, 5})` | `9` | 可直接传数组 |

**重载决议阶段**：① 严格调用（允许宽化，不装箱、不变长参数）→ ② 宽松调用（允许装箱/拆箱）→ ③ 可变参数。编译期按**静态类型**选。

**错题记录**：
- `swap` 不是"引用的副本"，是基本类型值副本。
- `change` 无效的根因是值传递，不是 String 不可变。
- `f((short)1)` 选了 `int`（宽化 + 更具体），不是 long/Integer。

## 五、Ex5　FastSum（快速 IO）

- 用 `BufferedReader` + `StringTokenizer` 读；`PrintWriter(BufferedWriter(OutputStreamWriter(System.out)))` 输出；结束 `out.flush()`。
- 测试通过：`printf "5 7\n1 2 3\n4 5\n"` → `12 / 15`；`printf "3 1\n10 20 30\n"` → `4 / 60`。
- 改进点：
  1. 未读够 n 个就到 EOF 时 `br.readLine()` 返回 `null`，`new StringTokenizer(null)` 抛 NPE → 先判 `line != null`，空行 `isBlank()` 跳过；
  2. 求和用 `long` 防溢出；
  3. 可用 try-with-resources 或 `close()` 代替手工 flush。
- 多组数据：`String line; while ((line = br.readLine()) != null) { ... }`。

## 六、Ex6　口述与命名规范

1. **`new String("abc")` 创建几个对象**：常量池没有 `"abc"` → 2 个（池中字面量 + 堆上 new）；已有 → 1 个（只剩堆上 new）。
2. **String 不可变的理由**：
   - 字符串常量池共享，若可变会互相污染；
   - `hashCode` 只算一次可缓存，适合做 HashMap 的 key；
   - 天然线程安全；
   - 安全性：类名、路径、URL、数据库连接串作为参数不会被中途篡改。
   （实现上：类 `final`，内部 `byte[] value` 为 `final` 且不对外暴露。）
3. **值传递**：方法得到的是实参引用的**副本**，与实参指向同一个对象——修改对象内容对外可见（`append`）；让副本指向新对象（`reassign`）不影响外部引用。Java 没有引用传递（"引用传递"指能改外部变量本身的指向）。
4. **命名规范**：类 `UserService`（UpperCamelCase）、常量 `MAX_RETRY_COUNT`（UPPER_SNAKE_CASE）、方法 `getUserInfo`（lowerCamelCase）、参数 `userId`（lowerCamelCase）。

## 七、本轮错题回顾

- **Ex1**：`b == c` 误判 false → 常量折叠条件（final 常量变量）。
- **Ex2**：`c == 128` 误判 false、`o == m + n` / `l1.equals(127)` 理由错、`x == 0` 未答（拆箱 NPE）。
- **Ex3**：① 不是拆箱；② `split(".")` 输出 0；③ 返回值没接；⑤ equals；⑥ 左结合。
- **Ex4**：`swap` 基本类型值副本；`change` 根因值传递；`f((short)1)` 宽化选 int。
- **Ex5**：通过；记住 EOF 判 null 与 long 求和。
- **Ex6**：通过；补"安全性"理由。

## 复盘检查

- [ ] 能不看文档说出 `==` 在「字符串 / 包装类 / 包装类与基本类型」三种场景比的是什么
- [ ] 能解释常量折叠的条件
- [ ] 能用 `append` / `reassign` 讲清值传递
- [ ] 记得 `split` 是正则、`.` 要写 `\\.`
