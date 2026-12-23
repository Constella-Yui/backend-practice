# backend-practice

Java 后端练习仓库 · JDK 21 · IntelliJ IDEA

配合《Java基础详解（一）：语言核心》按轮次练习；Hot 100 刷题单独放在 `src/leetcode/`。

## 目录结构

```text
src/
├── syntax/
│   ├── r1/          # 3.1.1~3.1.7  程序结构、类型、运算符、转换、流程控制、数组
│   └── r2/          # 3.1.8~3.1.12 String、包装类、参数传递、IO 速查、编码规范
├── oop/
│   ├── r3/          # 3.2 类与对象、初始化顺序、封装、继承、多态
│   ├── r4/          # 3.2 抽象类/接口、final、Object、内部类、枚举、record
│   └── r5/          # 3.2 Lambda、Stream、Optional、设计模式
├── exception/r6/    # 3.3 异常体系、try-catch-finally、try-with-resources、异常链
├── generics/r7/     # 3.4 泛型类/方法、类型擦除、通配符 PECS、统一返回
├── io/r8/           # 3.5 File/Path、字节流/字符流、序列化、BIO/NIO/AIO、零拷贝
├── reflect/r9/      # 3.6 反射 + 3.7 注解（含自定义注解 + 反射读取）
├── collection/
│   ├── r10/         # 3.8.1~3.8.5 集合框架、ArrayList、Set 家族
│   ├── r11/         # 3.8.6~3.8.8 HashMap、LinkedHashMap/LRU、TreeMap
│   └── r12/         # 3.8.9~3.8.14 ConcurrentHashMap、Queue、COW、工具类
├── concurrency/
│   ├── r13/         # 3.9.1~3.9.6 线程基础、状态、JMM、volatile
│   ├── r14/         # 3.9.7~3.9.10 synchronized、ReentrantLock、AQS、读写锁
│   ├── r15/         # 3.9.11~3.9.15 CAS、原子类、ThreadLocal、线程池、JUC 工具
│   └── r16/         # 3.9.16~3.9.20 CompletableFuture、ForkJoin、死锁、生产者消费者
├── jvm/
│   ├── r17/         # 3.10.1~3.10.4 JVM 内存结构、对象、GC
│   └── r18/         # 3.10.5~3.10.9 类加载、字节码/JIT、排查工具、调优
├── maven/r19/       # 3.11 Maven（面试优先级低）
└── leetcode/        # LeetCode Hot 100 刷题代码
notes/               # 错题本、复盘记录、10 天实习面试练习计划
```

## 进度

| 轮次 | 内容 | 状态 | 日期 |
|---|---|---|---|
| R1 | 3.1.1~3.1.7 语法基础 | ✅ | 2026-12-23 |
| R2 | 3.1.8~3.1.12 String/包装类/参数传递 | ✅ | 2026-12-23 |
| R3 | 3.2 类、初始化顺序、封装、继承、多态 | ⬜ | |
| R4 | 3.2 抽象类/接口、final、Object、内部类、枚举、record | ⬜ | |
| R5 | 3.2 Lambda、Stream、Optional、设计模式 | ⬜ | |
| R6 | 3.3 异常 | ⬜ | |
| R7 | 3.4 泛型 | ⬜ | |
| R8 | 3.5 IO 与 NIO | ⬜ | |
| R9 | 3.6 反射 + 3.7 注解 | ⬜ | |
| R10 | 3.8.1~3.8.5 集合框架、ArrayList、Set 家族 | ⬜ | |
| R11 | 3.8.6~3.8.8 HashMap、LinkedHashMap/LRU、TreeMap | ⬜ | |
| R12 | 3.8.9~3.8.14 ConcurrentHashMap、Queue、COW、工具类 | ⬜ | |
| R13 | 3.9.1~3.9.6 线程基础、状态、JMM、volatile | ⬜ | |
| R14 | 3.9.7~3.9.10 synchronized、ReentrantLock、AQS、读写锁 | ⬜ | |
| R15 | 3.9.11~3.9.15 CAS、原子类、ThreadLocal、线程池、JUC 工具 | ⬜ | |
| R16 | 3.9.16~3.9.20 CompletableFuture、ForkJoin、死锁、生产者消费者 | ⬜ | |
| R17 | 3.10.1~3.10.4 JVM 内存结构、对象、GC | ⬜ | |
| R18 | 3.10.5~3.10.9 类加载、字节码/JIT、排查工具、调优 | ⬜ | |
| R19 | 3.11 Maven（面试优先级低，10 天计划内可选） | ⬜ | |
| Hot 100 | 10 天刷题计划 | ⬜ | |

状态标记：⬜ 未开始 · 🟡 进行中 · ✅ 已完成

10 天面试导向练习计划见 [notes/10天实习面试练习计划.md](notes/10天实习面试练习计划.md)。

## 书写约定

- 包名与目录严格对应：`src/syntax/r1/Ex1.java` → 第一行 `package syntax.r1;`
- 一题一文件，一个 `public` 类，类名与文件名一致
- 每个文件带 `main` 自测，保证可独立运行
- 辅助类写成非 `public`，放在同一个文件里

## 命令行编译运行

```bash
cd C:/Users/Lenovo/Desktop/后端学习/practice
javac -encoding UTF-8 -d out src/syntax/r1/Ex1.java
java -cp out syntax.r1.Ex1
```

IDEA 中直接点击 `main` 方法左侧的绿色三角运行，输出目录 `out/` 已被 `.gitignore` 忽略。

## 提交规范

```bash
git add .
git commit -m "round1: 语法基础 3.1.1-3.1.7"
git push
```

提交前确认 `git status` 中没有 `.class`、`out/`、`.idea/` 等产物。
