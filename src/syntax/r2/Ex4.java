package syntax.r2;

public class Ex4 {
    static void swap(int a,int b){int t=a;a=b;b=t;}
    static void append(StringBuilder sb){sb.append("!");}
    static void reassign(StringBuilder sb){sb=new StringBuilder("x");}
    static void change(String s){s=s+"world";}
    static int sum(int... nums){int s=0;for(int n:nums)s+=n;return s;}
    static String f(int x){return "int";}
    static String f(long x){return "long";}
    static String f(Integer x){return "Integer";}

    public static void main(String[] args){
        int x=1,y=2;
        swap(x,y);
        System.out.println(x+" "+y);
        //1 2  基本类型参数传的是值的副本，方法内交换的是形参，与实参无关
        StringBuilder sb=new StringBuilder("a");
        append(sb);
        reassign(sb);
        System.out.println(sb);
        //a!
        //append修改的是sb这个引用指向的可变字符串本身，reassign无效是因为无法让外部引用指向新对象
        String s="hello";
        change(s);
        System.out.println(s);
        //hello  Java 只有值传递：副本被重新指向新 String，不影响外部引用（根因是值传递，不是 String 不可变）
        System.out.println(f(1));//int
        System.out.println(f(Integer.valueOf(1)));//Integer  实参静态类型就是 Integer，与 f(Integer) 精确匹配
        System.out.println(f((short)1));//int  short 宽化；int 比 long 更具体（重载决议第一阶段，不装箱）
        System.out.println(sum());//0
        System.out.println(sum(1,2,3));//6
        System.out.println(sum(new int[]{4,5}));//9
    }
}
