package oop.r3;

/**
 * R3 练习 3：多态、字段隐藏与转型（3.2.3）
 *
 * 第 1 题：预测输出（按顺序写出所有打印行），再运行对照。
 * 第 2 题：先在注释里回答，再自己写代码/去掉注释验证。
 */
public class Poly {

    static class Shape {
        String name = "Shape";
        String info() { return "Shape.info"; }
        static String tag() { return "Shape.tag"; }
    }

    static class Circle extends Shape {
        String name = "Circle";
        @Override
        String info() { return "Circle.info"; }
        static String tag() { return "Circle.tag"; }
        String area() { return "Circle.area"; }
    }

    static String describe(Shape s) { return "Shape 参数"; }
    static String describe(Object o) { return "Object 参数"; }

    public static void main(String[] args) {
        System.out.println("--- 第 1 题 ---");
        // 预测（共 6 行，按顺序）：
        // 1.Shape
        // 2.Circle.info
        // 3.Shape.tag
        // 4.Circle
        // 5.Shape 参数
        // 6.Object 参数
        Shape s = new Circle();
        System.out.println(s.name);
        System.out.println(s.info());
        System.out.println(s.tag());
        System.out.println(((Circle) s).name);
        System.out.println(describe(s));
        System.out.println(describe("hello"));
        // 逐行原因：
        // 1. s.name → Shape：字段没有多态，编译期按引用类型 Shape 绑定（getfield Shape.name）
        // 2. s.info() → Circle.info：实例方法被重写，invokevirtual 运行期按实际对象 Circle 分派
        // 3. s.tag() → Shape.tag：static 方法没有多态，按引用类型 Shape 绑定
        // 4. ((Circle) s).name → Circle：强转后编译期类型是 Circle，访问到的是 Circle.name
        // 5. describe(s) → Shape 参数：重载看静态类型 Shape，选更具体的 describe(Shape)
        // 6. describe("hello") → Object 参数：没有 describe(String)，String 向上宽化到 Object

        /*
         * 第 2 题：先回答，再验证（验证时可以临时写代码或取消注释）
         * (1) Object o = s; 之后想调用 info()，为什么 o.info() 编译不过？应该怎么写？
         *     → 编译期按引用类型决定能调用哪些方法：o 的静态类型是 Object，Object 里没有 info()，
         *       所以 o.info() 编译不过。（Object o = s; 本身合法，向上转型自动完成，不需要构造方法）
         *     → 写法：((Shape) o).info() 或 ((Circle) o).info()，运行期仍按实际对象 Circle 分派，输出 Circle.info；
         *       或模式匹配：if (o instanceof Circle c) System.out.println(c.info());
         * (2) Shape s = new Circle(); 执行完后，堆上创建了几个对象？分别是什么类？
         *     → 1 个，堆上只有 1 个 Circle 对象：继承自 Shape 的字段 name 直接嵌在这个 Circle 对象里
         *       （所以对象内部有两个 name 槽位：Shape.name 和 Circle.name）。
         *       Shape s 是 main 栈帧里的引用变量（存对象地址），不在堆上，也不是对象。
         * (3) Circle c = (Circle) new Shape(); 运行会怎样？
         *     → 编译通过（Shape 与 Circle 有继承关系，编译器允许强转），运行时抛 ClassCastException：
         *       class oop.r3.Poly$Shape cannot be cast to class oop.r3.Poly$Circle
         *       强转不改变对象类型、不创建新对象，只做运行时检查；不确定时先 instanceof 再转。
         * (4) Shape 里没有 area()，Circle 里有 area()。写 Shape s2 = new Circle(); s2.area();
         *     能编译吗？为什么？要调用 area() 应该怎么办？
         *     → 不能编译。Shape 是类（父类，不是接口），编译器只按引用类型 Shape 检查有没有 area()。
         *     → 两种办法：① 强转 ((Circle) s2).area()（先确保实际类型是 Circle，否则 ClassCastException）；
         *       ② 在 Shape 中声明 area()，Circle 用 @Override 重写，通过多态调用（推荐的设计方式）。
         */
    }
}
