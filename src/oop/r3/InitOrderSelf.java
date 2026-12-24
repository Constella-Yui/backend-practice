package oop.r3;

/**
 * R3 手写题：自己出一道初始化顺序题并预测输出
 *
 * 要求：
 * 1. 至少包含 父类 / 子类 的 静态块、实例块、构造器，以及一个实例字段的初始化；
 * 2. 先在「我的预测」里写出输出，再运行验证；
 * 3. 如果有预测错的行，把原因写在下面。
 */
public class InitOrderSelf {
    static class P {
        static { System.out.println("P static"); }
        int x = 1;
        { System.out.println("P inst, x=" + x); }
        P() { System.out.println("P ctor"); }
    }
    static class C extends P {
        static { System.out.println("C static"); }
        int y = 2;
        { System.out.println("C inst, y=" + y); }
        C() { System.out.println("C ctor"); }
    }
    public static void main(String[] args) {
        new C();
        // 我的预测：
        //P static
        //C static
        //P inst, x=1
        //P ctor
        //C inst, y=2
        //C ctor
        // 实际输出：
        //P static
        //C static
        //P inst, x=1
        //P ctor
        //C inst, y=2
        //C ctor
        // 预测错的原因（全对写"无"）
        // 无
        // 小结：静态部分（静态字段 / 静态块）只在类初始化时执行一次，且父类先于子类；
        // 实例部分每次 new 都执行：父类实例块 → 父类构造 → 子类实例块 → 子类构造。
        // 细节：int x = 1 写在实例块前面，所以块里打印 x=1；若挪到实例块后面，块里打印的就是默认值 0。
    }
}
