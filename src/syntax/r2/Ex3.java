package syntax.r2;

public class Ex3 {
    public static void main(String[] args) {
        String name=null;
        if("admin".equals(name)){//对 null 引用调用实例方法会 NPE（不是拆箱）；常量放前面可避免
            System.out.println("welcome");
        }

        String[] parts = "2026.12.23".split("\\.");
        System.out.println(parts.length);
        //输出3 [2026, 12, 23]；split 参数是正则，原题 "." 匹配任意字符会切成 0 段，必须写 "\\."

        String s="hello";
        s=s.toUpperCase();//String 不可变：返回新对象，必须重新赋值，否则打印仍是 hello
        System.out.println(s);

        Integer retry=1;
        int r=retry;//原题 retry=null 时自动拆箱会抛 NPE（Integer.intValue()），这里改为非空

        Integer a=128,b=128;
        System.out.println(a.equals(b));//true：equals 比较值；a==b 才是 false（128 超出缓存，引用不同）

        System.out.println("total="+(1+2));
        //total=3；原题不加括号时 "+" 左结合，先 "total="+1 得 "total=1"，再 +2 得 "total=12"
    }
}
