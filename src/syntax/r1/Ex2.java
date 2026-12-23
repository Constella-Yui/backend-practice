package syntax.r1;

public class Ex2 {
    static int count;
    private int x=1;
    //private 是封装，与字段是基本类型还是引用类型无关；实例字段通常都应私有，通过方法暴露
    //原题把它设为实例字段，是为了让静态方法 inc() 访问出错
    static void inc(){
        //静态方法没有 this，不能直接访问实例字段/实例方法（原题 x++ 处编译失败）
        count++;
    }
    void check(int day){
        switch(day){
            case 1:System.out.println("Mon");break;//原题缺 break 会贯穿执行 case 2、3，打印 Mon/Tue/Wed
            case 2:System.out.println("Tue");break;
            case 3:System.out.println("Wed");break;
            default:System.out.println("Other");
        }
        boolean flag=true;
        if(flag){
            //int 不能转 boolean，boolean 不参与任何数值转换（(boolean) flag 同样非法）
            System.out.println("ok");
        }
        do{
            count--;
        }while(count>0);
        //do-while 后必须有分号；且 do-while 至少执行一次：count 初值 0，执行后变 -1
    }
    public static void main(String[] args){
        int local=1;
        new Ex2().check(1);
        System.out.println(local);
        //局部变量没有默认值，使用前必须明确赋值；成员变量/静态变量才有默认值 0/false/null
    }
}
