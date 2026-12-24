package oop.r3;

/**
 * R3 练习 1：初始化顺序预测（3.2.1）
 *
 * 做法：先不要运行！在第 1~3 题的注释里按顺序写出你预测的输出（一行一个），
 * 全部写完后运行本文件对照。预测错的地方把原因写在最后。
 *
 * 口诀：父类静态 → 子类静态 → 父类实例块 → 父类构造 → 子类实例块 → 子类构造
 * 计数：静态部分只在类初始化时执行一次；实例部分每次 new 都执行。
 */
public class InitOrder {

    static class A {
        static { System.out.println("A static"); }
        { System.out.println("A instance"); }
        A() { System.out.println("A ctor"); }
    }

    static class B extends A {
        static { System.out.println("B static"); }
        { System.out.println("B instance"); }
        B() { System.out.println("B ctor"); }
    }

    static class C {
        static int v = init("C.v 赋值");
        static { System.out.println("C static block"); }
        static int init(String msg) {
            System.out.println(msg);
            return 1;
        }
    }

    static class Base {
        Base() {
            System.out.println("Base ctor 开始");
            print();
            System.out.println("Base ctor 结束");
        }
        void print() { System.out.println("Base.print"); }
    }

    static class Sub extends Base {
        int x = 10;
        { System.out.println("Sub instance, x=" + x); }
        Sub() {
            System.out.println("Sub ctor, x=" + x);
        }
        @Override
        void print() { System.out.println("Sub.print, x=" + x); }
    }

    public static void main(String[] args) {
        System.out.println("--- 第 1 题：连续两次 new B() ---");
        // 预测（第 1 次 new B() 的输出，接着写第 2 次 new B() 的输出）：
        //
        new B();
        //A static
        //B static
        //A instance
        //A ctor
        //B instance
        //B ctor
        new B();
        //A instance
        //A ctor
        //B instance
        //B ctor
        // 原因：第 1 次 new B() 先触发类初始化：父类静态块 A static → 子类静态块 B static（只执行一次）；
        // 再分配对象、执行实例部分：父类实例块 A instance → 父类构造 A ctor → 子类实例块 B instance → 子类构造 B ctor。
        // 第 2 次 new B() 时类已初始化过，静态块不再执行，只走实例部分。

        System.out.println("--- 第 2 题：打印 C.v 两次 ---");
        // 预测（注意 C 的静态初始化什么时候发生、发生几次）：
        System.out.println(C.v);
        //C.v 赋值
        //C static block
        //1
        System.out.println(C.v);
        //1
        // 原因：第一次访问 C.v 才触发 C 的类初始化（首次主动使用就触发，不一定要 new）；
        // 静态字段初始化和静态块按文本顺序执行：static int v = init(...) 写在静态块前面，
        // 所以先打印 "C.v 赋值" 再打印 "C static block"；第二次访问时 C 已初始化，静态部分不会再执行。
        System.out.println("--- 第 3 题：new Sub() ---");
        // 预测（注意 Base 构造器里调用的 print() 是哪个版本，此时 x 是多少）：

        new Sub();
        //Base ctor 开始
        //Sub.print, x=0
        //Base ctor 结束
        //Sub instance, x=10
        //Sub ctor, x=10
        // 原因：Base 构造器里调用的 print() 是实例方法且被 Sub 重写，运行时按实际对象类型 Sub 分派，
        // 所以调用 Sub.print；此时 super() 还没返回，Sub 的 int x = 10 尚未执行，x 是清零后的默认值 0。
        // 结论：不要在构造器里调用可重写方法。

    }
}
