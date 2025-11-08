package cn.edu.njupt.looploop;

public class Test5 {
    public static void main(String[] args) {
        /*
            制表符：\t
            长度可变的大空格，打印表格类数据的时候，可以让上下对齐

         */

        System.out.println("name    age    gender");
        System.out.println("张三    18      男");
        System.out.println("李四    19      女");
        System.out.println("_________________________");
        System.out.println("name\tage\t\tgender");
        System.out.println("张三\t\t18\t\t男");
        System.out.println("李四\t\t19\t\t女");
    }
}
