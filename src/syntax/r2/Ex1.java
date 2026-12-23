package syntax.r2;

public class Ex1 {
    public static void main(String[] args) {
        String s1="abc";
        String s2="abc";
        String s3=new String("abc");
        System.out.println(s1==s2);
        //true
        //s1与s2均为字符串常量池中同一对象的引用
        System.out.println(s1==s3);
        //false
        //s3是堆中新建对象的引用
        System.out.println(s1==s3.intern());
        //true
        //intern()返回了"abc"这个常量在常量池中的引用
        System.out.println(s1.equals(s3));
        //true
        //equals()比较的是两个引用指向的字符串本身

        final String a="a";
        String b=a+"b";
        String c="ab";
        System.out.println(b==c);
        //true
        //a为编译期常量，a+"b"被常量折叠为"ab"，那么b与c便同样是"ab"的引用
        String d=new String("a");
        String e=d+"b";
        System.out.println(e==c);
        //false
        //堆对象引用与常量池引用不同

        String x="hello";
        x.toUpperCase();
        x.replace("l","L");
        System.out.println(x);
        //hello
        //字符串类型不可变
        System.out.println(x.substring(1,5));
        //ello
        System.out.println(x.indexOf("l"));
        //2
    }
}
