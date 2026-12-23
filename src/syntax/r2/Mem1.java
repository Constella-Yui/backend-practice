package syntax.r2;

import java.util.Arrays;

/**
 * R2 补充题 1：堆栈与对象存储位置（预测输出 + 标注位置）
 *
 * 任务：
 * 1. 先不许运行，写出 6 行输出；
 * 2. 标注 ①~⑩ 的存储位置。如果它是一个变量，要分别说清楚：
 *    「变量/引用本身」在哪，「它指向或包含的数据」在哪。
 *    可选答案：栈帧局部变量表 / 堆中的对象内部 / 堆中的字符串常量池 / 方法区（类元信息）
 * 3. 预测完再运行对照。
 *
 * 提示：结合 notes/补充-堆栈与对象存储.md 第 5 节。
 */
class Student {
    static int count;              // ①
    int age;                       // ②
    String name;                   // ③

    Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    void grow() {
        age++;
    }
}

public class Mem1 {
    public static void main(String[] args) {
        int x = 10;                          // ④
        Student a = new Student(18, "Tom");  // ⑤
        Student b = a;                       // ⑥
        b.grow();
        System.out.println(a.age);                            // 第 1 行

        System.out.println(a == b);                           // 第 2 行

        String s1 = "Tom";
        String s2 = new String("Tom");       // ⑦
        System.out.println(a.name == s1);                     // 第 3 行
        System.out.println(a.name == s2);                     // 第 4 行

        int[] arr1 = {1, 2, 3};              // ⑧
        int[] arr2 = arr1;                   // ⑨
        arr2[0] = 100;
        System.out.println(arr1[0]);                          // 第 5 行

        int[] arr3 = Arrays.copyOf(arr1, 3); // ⑩
        System.out.println(arr3[0] + " " + (arr1 == arr3));   // 第 6 行
    }
}
