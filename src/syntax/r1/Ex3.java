package syntax.r1;
import java.util.Arrays;
public class Ex3 {
    public static void main(String[] args) {
        int[] b={3,1,2};
        int[] c=Arrays.copyOf(b,5);
        Arrays.sort(b);
        System.out.println(Arrays.toString(b));
        //[1,2,3]
        System.out.println(Arrays.toString(c));
        //[3, 1, 2, 0, 0]：新长度 > 原长度补默认值 0；新长度 < 原长度截断取前 newLength 个；负数抛 NegativeArraySizeException
        //copyOf 在 sort 之前执行是值拷贝，之后 sort(b) 不影响 c
        System.out.println(Arrays.binarySearch(b,2));
        //1：要求数组已排序；找不到时返回 -(插入点) - 1
        System.out.println(Arrays.equals(b,c));
        //false：长度不同直接不等
        int[][] e={{1},{1,2},{1,2,3}};
        System.out.println(Arrays.deepToString(e));
        //[[1], [1, 2], [1, 2, 3]]：实际输出逗号后带空格；嵌套数组必须用 deepToString
        System.out.println(e.length+" "+e[1].length);
        //3 2
    }
}
