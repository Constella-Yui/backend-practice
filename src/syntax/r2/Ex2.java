package syntax.r2;

public class Ex2 {
    public static void main(String[] args) {
        Integer a=127,b=127;
        Integer c=128,d=128;
        System.out.println(a==b);
        //true
        //127在Integer缓存范围内，故a与b均为缓存中127的引用
        System.out.println(c==d);
        //false
        //128超出Integer缓存范围，即使值相同也会不断创建新对象
        System.out.println(c.equals(d));
        //true
        //equals比较的是值本身
        Long l1=127L,l2=127L;
        System.out.println(l1==l2);
        //true
        //127L在Long缓存范围内
        System.out.println(l1.equals(127));
        //false
        //Long的equals判定127不是long类型直接返回false
        Integer m=1,n=2,o=3;
        System.out.println(o==m+n);
        //true
        //m与n先拆箱后运算变为int类型3，o也拆箱为int3，两者相等
        System.out.println(c==128);
        //true
        //c拆箱变为int 128，两者相同
        Integer x=null;
        //System.out.println(x==0);
        System.out.println(x==null);
        //null无法拆箱，应当使用x==null
    }
}
