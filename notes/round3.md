# R3 类与对象、初始化顺序、封装、继承与多态（3.2.1 ~ 3.2.3）

日期：2026-12-24
内容：类初始化与实例初始化顺序、访问修饰符、重写规则、多态、重载 vs 重写、字段隐藏与转型
代码：`src/oop/r3/`（`InitOrder`、`OverrideVsOverload`、`Poly`、`InitOrderSelf`）

---

## 核心记忆（3 个关键词）

1. **初始化顺序**：父类静态 → 子类静态 → 父类实例块 → 父类构造 → 子类实例块 → 子类构造
2. **分派规则**：**实例方法**看运行时实际对象（vtable）；**字段 / static 方法 / private 方法**看引用变量的编译期类型
3. **重写规则**：两同两小一大

---

## 一、InitOrder　初始化顺序

### 实际输出

| 题 | 代码 | 输出 |
|---|---|---|
| 1 | `new B(); new B();`（B extends A，父子都有静态块/实例块/构造器） | 第 1 次：`A static` → `B static` → `A instance` → `A ctor` → `B instance` → `B ctor`；第 2 次：`A instance` → `A ctor` → `B instance` → `B ctor` |
| 2 | `System.out.println(C.v);` 两次（`static int v = init("C.v 赋值");` 写在静态块前面） | 第 1 次：`C.v 赋值` → `C static block` → `1`；第 2 次：`1` |
| 3 | `new Sub();`（`Base` 构造器里调用 `print()`，`Sub` 重写了 `print()` 且 `int x = 10`） | `Base ctor 开始` → **`Sub.print, x=0`** → `Base ctor 结束` → `Sub instance, x=10` → `Sub ctor, x=10` |

### 要点

- **类初始化只执行一次**，且**父类先于子类**：`A static` → `B static`。第 2 次 `new B()` 时类已初始化，静态块不再执行。
- **触发时机**：首次主动使用该类（`new`、访问静态字段/静态方法等）就会触发类初始化，不一定要 `new`（第 2 题第一次访问 `C.v` 时触发）。
- **静态部分按文本顺序执行**：`static int v = init(...)` 在静态块前面，所以先打印 `C.v 赋值` 再打印 `C static block`。
- **实例部分每次 `new` 都执行**：父类实例块 → 父类构造器 → 子类实例块 → 子类构造器。
- **构造器里调用可重写方法（高频坑）**：
  - `Base()` 里写 `print()`，编译期检查 `Base` 有 `print()`（通过），运行期按**实际对象 `Sub`** 分派 → 调用 `Sub.print()`；
  - 此时 `super()` 还没返回，`Sub` 的 `int x = 10` 尚未执行，`x` 是对象分配后清零的**默认值 0**；
  - 结论：**不要在构造器里调用可重写方法**。若 `print()` 是 `private` / `final` / `static`，才轮到 `Base.print`。
- **C++ 对照**：C++ 构造基类子对象期间虚调用走**基类版本**；Java 父类构造器里的实例方法调用已经走**子类重写版本**，这是两门语言的重点差异。

## 二、OverrideVsOverload　重载 vs 重写

### 第 1 题：多态调用与重载（7 行）

| # | 代码 | 输出 | 原因 |
|---:|---|---|---|
| 1 | `Animal a1 = new Dog(); a1.name();` | `Dog` | 实例方法被 `Dog` 重写，运行期按实际对象 `Dog` 分派 |
| 2 | `a1.kind();` | `Animal static` | static 方法没有多态，按引用类型 `Animal` 绑定 |
| 3 | `Dog d1 = new Dog(); d1.name();` | `Dog` | 实际对象是 `Dog` |
| 4 | `d1.kind();` | `Dog static` | static 方法按引用类型 `Dog` 绑定（`Dog.kind` 是**隐藏** `Animal.kind`，不是重写） |
| 5 | `Animal a2 = new Animal(); a2.name();` | `Animal` | 实际对象是 `Animal` |
| 6 | `f(a1)`（`f(Animal)` / `f(Dog)` 重载） | `f(Animal)` | 重载看编译期静态类型，`a1` 是 `Animal`（即使实际对象是 `Dog`） |
| 7 | `f(d1)` | `f(Dog)` | 编译期静态类型是 `Dog` |

### 第 2 题：重载决议（5 行）

`g(1)`→`g(int)`，`g(1L)`→`g(long)`，`g(Integer.valueOf(1))`→`g(Integer)`，`g('a')`→`g(char)`，`g((short) 1)`→`g(int)`。

**重载三阶段**（编译期按实参静态类型）：
1. **严格匹配**：允许基本类型宽化，**不装箱**、不变长参数 → `(short)1` 没有 `short` 重载，宽化为 `int` 选 `g(int)`；`1`、`1L`、`'a'`、`Integer` 都在这一阶段精确匹配；
2. 装箱/拆箱匹配 → 只有第一阶段没找到时才进入，所以不会选 `g(Integer)`；
3. 可变参数。

### 第 3 题：能否编译

| # | 代码 | 能否编译 | 原因 |
|---:|---|---|---|
| 1 | 子类 `@Override protected void foo()`，父类 `public` | ❌ 不能 | 重写访问权限不能变小（`public → protected`） |
| 2 | 父类实例方法 `bar()`，子类 `@Override public static void bar()` | ❌ 不能 | `static` 方法不能重写实例方法；`@Override` 不能标在 static 方法上（javac 报 2 个错）。去掉 `@Override` 只是隐藏，能编译但不是重写 |
| 3 | 父类 `void baz()`，子类 `@Override public int baz()` | ❌ 不能 | `void` 与 `int` 返回类型不兼容；**协变只适用于引用类型**（子类返回父类返回类型的子类），void / 基本类型必须完全相同 |
| 4 | 父类 `private void qux()`，子类 `@Override void qux()` | ❌ 不能 | `private` 方法对子类不可见、不参与继承，`C5.qux()` 是**新方法**不是重写，`@Override` 检查失败。去掉 `@Override` 可编译，但那不是重写，也谈不上权限比较 |
| 5 | 父类 `Number get()`，子类 `@Override Integer get()` | ✅ 能 | 返回类型协变，`Integer` 是 `Number` 的子类 |
| 6 | `h(String)` 与 `h(Integer)` 重载，调用 `h(null)` | ❌ 不能 | **歧义**：`null` 可赋给两者，String 与 Integer 无继承关系、同样具体，编译期选不出最具体的方法（对 h 的引用不明确）。强转 `h((String) null)` 解决 |

### 重写 vs 重载

| | 重写 Override | 重载 Overload |
|---|---|---|
| 绑定时机 | 运行期（动态分派） | 编译期 |
| 看什么 | 实际对象类型 | 实参的静态类型 |
| 位置 | 子类重写父类方法（继承关系） | 同一个类（或父子类）中方法名相同、参数不同 |
| 参数 | 必须相同 | 必须不同（个数/类型/顺序） |
| 返回类型 | 相同或协变（引用类型） | 无限制 |
| 访问权限 | 不能变小 | 无限制 |
| 不能重写的方法 | `final`（禁止）、`static`（隐藏）、`private`（不可见） | — |

**重写规则「两同两小一大」**：方法名 + 参数相同；返回值 / 抛出受检异常 ≤ 父类；访问权限 ≥ 父类。加 `@Override` 让编译器检查。

## 三、Poly　多态、字段隐藏与转型

### 第 1 题（6 行）

```java
Shape s = new Circle();
```

| # | 代码 | 输出 | 原因 |
|---:|---|---|---|
| 1 | `s.name` | `Shape` | **字段没有多态**，编译期按引用类型 `Shape` 绑定（`getfield Shape.name`）；`Circle.name` 是隐藏 |
| 2 | `s.info()` | `Circle.info` | 实例方法被重写，`invokevirtual` 运行期按实际对象 `Circle` 分派 |
| 3 | `s.tag()` | `Shape.tag` | static 方法没有多态，按引用类型 `Shape` 绑定 |
| 4 | `((Circle) s).name` | `Circle` | 强转后编译期类型是 `Circle`，访问到 `Circle.name` |
| 5 | `describe(s)` | `Shape 参数` | 重载看静态类型 `Shape`，选更具体的 `describe(Shape)` |
| 6 | `describe("hello")` | `Object 参数` | 没有 `describe(String)`，`String` 向上宽化到 `Object` |

### 第 2 题（4 问）

1. **`Object o = s; o.info()` 为什么编译不过**：赋值 `Object o = s;` 本身合法（向上转型自动完成，**不需要构造方法**）；编译期按引用类型决定能调用哪些方法，`Object` 里没有 `info()`。
   写法：`((Shape) o).info()` 或 `((Circle) o).info()`（运行期仍按实际对象 `Circle` 分派，输出 `Circle.info`）；或 `if (o instanceof Circle c) c.info();`。
2. **`Shape s = new Circle();` 堆上创建几个对象**：**1 个**，只有 1 个 `Circle` 对象。继承自 `Shape` 的字段 `name` 直接嵌在 `Circle` 对象内部（对象里有两个 `name` 槽位：`Shape.name` 和 `Circle.name`，通过 `s.name` 访问的是父类那个）。`Shape s` 是 `main` 栈帧里的**引用变量**（存地址），不在堆上，也不是对象。
3. **`(Circle) new Shape()`**：编译通过（有继承关系，编译器允许强转），运行抛 `ClassCastException: class oop.r3.Poly$Shape cannot be cast to class oop.r3.Poly$Circle`。强转**不改变对象类型、不创建新对象**，只做运行时检查；不确定时先 `instanceof`。
4. **`Shape s2 = new Circle(); s2.area();`**（`area()` 只在 `Circle` 里）：不能编译，编译器只按引用类型 `Shape` 检查有没有 `area()`。要做的话：① 强转 `((Circle) s2).area()`（先确保实际是 `Circle`）；② 在 `Shape` 中声明 `area()`，`Circle` 用 `@Override` 重写（多态调用，推荐）。

### 封装与访问修饰符（3.2.2）

| 修饰符 | 本类 | 同包 | 子类（不同包） | 任意位置 |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| 默认（不写） | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

成员变量一律 `private` + `getter/setter`；Lombok `@Data` 不要用在实体类上（无参构造 / `toString` 循环引用问题）。

### 多态的本质

- **编译期**：看**引用类型**能调用哪些方法（所以 `Shape s` 不能调 `area()`、`Object o` 不能调 `info()`）。
- **运行期**：看**实际对象类型**决定调用哪个实现（虚方法表 vtable，字节码 `invokevirtual`）。
- **字段、static 方法、private 方法**：静态绑定，不参与多态（字段是隐藏，static 是隐藏）。
- 多态三要素：**继承 + 重写 + 父类引用指向子类对象**。
- C++ 对照：Java 实例方法默认就是虚方法（除 `final`/`static`/`private`），不需要 `virtual`；C++ 需要显式 `virtual`。

## 四、InitOrderSelf　自出初始化顺序题

自出的题目：父类 `P`（静态块、`int x = 1`、实例块打印 `x`、构造器）→ 子类 `C`（静态块、`int y = 2`、实例块打印 `y`、构造器），`new C()`。

预测 = 实际：`P static` → `C static` → `P inst, x=1` → `P ctor` → `C inst, y=2` → `C ctor`，全对。

细节：`int x = 1` 写在实例块**前面**所以块里打印 1；若挪到实例块后面，块里打印的就是默认值 0（和第 3 题同一原理）。

## 五、口述必会（P0）

- 初始化顺序：父类静态 → 子类静态 → 父类实例块 → 父类构造 → 子类实例块 → 子类构造；静态只执行一次。
- 为什么不要在构造器里调用可重写方法：会调到子类重写版本，但此时子类字段还是默认值 0/null。
- 重写规则「两同两小一大」；`private`（不可见）/ `static`（隐藏）/ `final`（禁止）不能被重写。
- 重载 vs 重写：编译期静态类型 vs 运行期实际对象；重载三阶段严格 → 装箱 → 可变参数；`h(null)` 歧义。
- 多态的体现：`Animal a = new Dog(); a.name()` → Dog；`a.kind()` → Animal static（static 看引用类型）；`a.field` → 父类字段。
- 向上转型自动；向下转型需强转，运行时检查失败抛 `ClassCastException`，一般先 `instanceof`。
- 访问修饰符 4 种作用域表。
- String / StringBuilder / StringBuffer 区别（R2 自测回顾）、重载与重写的区别。

## 六、本轮错题回顾

- **InitOrder Q3**：把 `Base` 构造器里调用的 `print()` 写成 `Base.print` → 实例方法多态，运行期是 `Sub.print, x=0`。
- **OverrideVsOverload Q1 第 4 行**：`Dog d1; d1.kind()` 误写 `Animal static` → static 看引用类型，是 `Dog static`。
- **OverrideVsOverload Q3**：
  - (2) 不熟 → static 方法不能重写实例方法，`@Override` 也不能标 static；
  - (4) 误判「能，权限放宽」→ `private` 不可见、不参与继承，是**新方法**不是重写；
  - (6) 不熟 → `null` 重载歧义，无继承关系同样具体，编译报「对 h 的引用不明确」。
- **Poly Q1**：第 1 行 `s.name` 误写 `Circle`、第 3 行 `s.tag()` 误写 `Circle.tag` → 字段和 static 方法都不看实际对象，只有实例方法才多态。
- **Poly Q2**：
  - (1) 误以为 `Object o = s` 需要构造方法 → 是编译期类型 `Object` 没有 `info()`；
  - (2) 把引用变量算成对象 → 堆上只有 1 个 `Circle` 对象，引用在栈帧；
  - (3) 不会 → 运行期 `ClassCastException`；
  - (4) 把 `Shape` 说成接口 → `Shape` 是类。
- **根因一句话**：把「实例方法多态」错误地推广到了字段和 static 方法。记住 **invokevirtual 才动态分派**，`getfield` / `invokestatic` 都是编译期静态绑定。

## 复盘检查

- [ ] 能背出初始化顺序，并解释「`new Sub()` 时 `Sub.print, x=0`」的完整时间线
- [ ] 能说出字段、static 方法、实例方法、private 方法各自按什么绑定；`s.name` / `s.info()` / `s.tag()` 为什么分别输出 Shape / Circle.info / Shape.tag
- [ ] 能用「两同两小一大」讲重写规则，并说明 private / static / final 不能重写的原因
- [ ] 能讲清重载 vs 重写（绑定时机 + 看什么）和重载三阶段、`h(null)` 为什么歧义
- [ ] 能回答「`Shape s = new Circle();` 堆上有几个对象」和强转 `ClassCastException` 的原因

> 待办（时间紧顺延）：堆栈与对象存储补充——读 `notes/补充-堆栈与对象存储.md` §1~§5，做 `src/syntax/r2/Mem1.java`。
