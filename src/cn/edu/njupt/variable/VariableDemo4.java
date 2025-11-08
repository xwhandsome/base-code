package cn.edu.njupt.variable;

public class VariableDemo4 {
    public static void main(String[] args) {
        /*
            定义8种数据类型的变量

            整数类型：byte short int long
            浮点类型：float double
            布尔类型：boolean
            字符类型：char

            变量定义的格式：
                数据类型 变量名 = 值;
         */
        //定义byte 变量
        byte a = 10;
        System.out.println(a);

        //定义short变量
        short b = 32767;
        System.out.println(b);

        //定义int变量
        int c = 2147483647;
        System.out.println(c);

        //定义long变量
        //细节：long类型变量必须以L结尾
        long d = 9223372036854775807L;
        System.out.println(d);

        //定义浮点类型变量
        //细节：float类型变量必须以F或f结尾
        float e = 3.14F;
        System.out.println(e);

        //定义double变量
        double f = 3.14;
        System.out.println(f);

        //定义字符类型变量
        char g = '中';
        System.out.println(g);

        //定义布尔类型变量
        boolean h = true;
        System.out.println(h);
    }
}
