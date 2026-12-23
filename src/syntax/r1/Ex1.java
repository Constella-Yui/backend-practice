package syntax.r1;

public class Ex1 {
    public static void main(String[] args){
        int a=010;
        int b=1<<32;
        byte c=100;
        c+=28;//复合赋值自带隐式窄化
        int d=(int)1e20;
        byte e=(byte)200;
        char f='A'+1;
        System.out.println(a);
        //0开头的int字面量为八进制，a实际为8
        System.out.println(b);
        //int 的移位距离只看低 5 位（distance & 0x1f，即对 32 取余），long 看低 6 位
        //32 & 31 = 0，所以 1 << 32 等价于 1 << 0，结果是 1
        //1
        System.out.println(c);
        //c += 28 等价于 c = (byte)(c + 28)，复合赋值自带隐式窄化
        //100 + 28 = 128 超出 byte 范围 [-128, 127]，回绕为 -128
        System.out.println(d);
        //1e20 是 double 字面量；浮点转整数不是回绕而是饱和：超出范围取边界 MAX/MIN，NaN 转 0
        //2147483647
        System.out.println(e);
        //200 取低 8 位是 0xC8，按有符号 byte 读：200 - 256 = -56
        System.out.println(f);
        //char 是 UTF-16 码元，'A' 的编码值是 65；'A' + 1 提升为 int 66
        //它是编译期常量且在 char 范围内，才允许不加强转赋给 char；println(char) 打印字符 B
    }
}
