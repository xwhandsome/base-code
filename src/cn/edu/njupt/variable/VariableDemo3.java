package cn.edu.njupt.variable;

public class VariableDemo3 {
    public static void main(String[] args) {
        /*
            变量的注意事项：
            1.只能存储一个值
            2.变量名称必须唯一
            3.变量在使用之前必须先赋值
            4.一条语句可定义多个变量，也可以连续赋值
         */

        //变量在使用之前必须先赋值
        /*int a = 10;
        System.out.println(a);*/

        int b, c, d ;
        /*b = 10;
        c = 20;
        d = 30;*/
        b = c = d = 10;
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}
