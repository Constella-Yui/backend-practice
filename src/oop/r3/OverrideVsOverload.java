package oop.r3;

/**
 * R3 练习 2：重载 vs 重写（3.2.3）
 *
 * 第 1、2 题：在注释里写预测输出，再运行对照。
 * 第 3 题：判断每组代码能否编译通过，把「能 / 不能 + 原因」写在横线后面（只判断，不要取消注释）。
 *
 * 关键点：重载看编译期静态类型，重写看运行期实际对象。
 */
public class OverrideVsOverload {

    static class Animal {
        public String name() { return "Animal"; }
        public static String kind() { return "Animal static"; }
    }

    static class Dog extends Animal {
        @Override
        public String name() { return "Dog"; }
        public static String kind() { return "Dog static"; }  // 隐藏，不是重写
    }

    static String f(Animal a) { return "f(Animal)"; }
    static String f(Dog d) { return "f(Dog)"; }

    static class OverloadDemo {
        static String g(int x) { return "g(int)"; }
        static String g(long x) { return "g(long)"; }
        static String g(Integer x) { return "g(Integer)"; }
        static String g(char x) { return "g(char)"; }
    }

    public static void main(String[] args) {
        System.out.println("--- 第 1 题：多态调用与重载 ---");
        // 预测（共 7 行，按顺序）：
        // 1.Dog
        // 2.Animal static
        // 3.Dog
        // 4.Dog static
        // 5.Animal
        // 6.f(Animal)
        // 7.f(Dog)
        Animal a1 = new Dog();
        System.out.println(a1.name());
        System.out.println(a1.kind());
        Dog d1 = new Dog();
        System.out.println(d1.name());
        System.out.println(d1.kind());
        Animal a2 = new Animal();
        System.out.println(a2.name());
        System.out.println(f(a1));
        System.out.println(f(d1));
        // 逐行原因：
        // 1. a1.name()：实例方法被 Dog 重写，运行期按实际对象 Dog 分派 → Dog
        // 2. a1.kind()：static 方法没有多态，按引用类型 Animal 绑定 → Animal static
        // 3. d1.name()：实际对象是 Dog → Dog
        // 4. d1.kind()：引用类型是 Dog → Dog static（Dog.kind 隐藏 Animal.kind，不是重写）
        // 5. a2.name()：实际对象是 Animal → Animal
        // 6. f(a1)：重载看编译期静态类型，a1 是 Animal → f(Animal)（虽然实际对象是 Dog）
        // 7. f(d1)：d1 是 Dog → f(Dog)

        System.out.println("--- 第 2 题：重载决议 ---");
        // 预测（共 5 行，按顺序）：
        // 1.int
        // 2.long
        // 3.Integer
        // 4.char
        // 5.int
        System.out.println(OverloadDemo.g(1));
        System.out.println(OverloadDemo.g(1L));
        System.out.println(OverloadDemo.g(Integer.valueOf(1)));
        System.out.println(OverloadDemo.g('a'));
        System.out.println(OverloadDemo.g((short) 1));
        // 原因：重载在编译期按实参静态类型决议，分三阶段：
        // 第一阶段严格匹配（允许宽化，不装箱）：1→g(int) 精确匹配，1L→g(long)，'a'→g(char)；
        // (short)1 没有 short 重载，宽化为 int 匹配 g(int)，不会进入后面的装箱阶段选 g(Integer)；
        // Integer.valueOf(1) 静态类型是 Integer，第一阶段精确匹配 g(Integer)。

        /*
         * 第 3 题：判断能否编译通过，写「能 / 不能 + 一句原因」。
         *
         * (1) class P2 { public void foo() {} }
         *     class C2 extends P2 { @Override protected void foo() {} }
         *     → 不能。重写方法访问权限不能收窄
         *
         * (2) class P3 { public void bar() {} }
         *     class C3 extends P3 { @Override public static void bar() {} }
         *     → 不能。static方法不能重写实例方法，@Override不能标在static方法上
         *       （javac 报 2 个错：bar() 无法覆盖 + 不能使用 @Override 注释静态方法；去掉 @Override 后
         *        static 方法只是隐藏，编译能过但不是重写）
         *
         * (3) class P4 { public void baz() {} }
         *     class C4 extends P4 { @Override public int baz() { return 1; } }
         *     → 不能 void和int返回类型不兼容（重写要求返回类型相同，或引用类型的协变子类；void/基本类型不行）
         *
         * (4) class P5 { private void qux() {} }
         *     class C5 extends P5 { @Override void qux() {} }
         *     → 不能。private父类方法对子类不可见、不参与继承，C5.qux() 是新方法不是重写，
         *       @Override 检查不到父类方法报错（去掉 @Override 可编译，但那就不是重写了）
         *
         * (5) class P6 { Number get() { return 1; } }
         *     class C6 extends P6 { @Override Integer get() { return 1; } }
         *     → 能 返回类型可协变（Integer 是 Number 的子类）
         *
         * (6) static String h(String s) { return "String"; }
         *     static String h(Integer i) { return "Integer"; }
         *     h(null)  → 不能。null 是歧义：String 和 Integer 都能接收 null，且两者无继承关系、同样具体，
         *                编译期选不出最具体的方法（对 h 的引用不明确）；强转 h((String) null) 可解决
         */
    }
}
