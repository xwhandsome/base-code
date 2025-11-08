package cn.edu.njupt.variable;

import java.util.Scanner;

public class VariableDemo6 {
    public static void main(String[] args) {
        /*
            键盘录入：
                1.找到Scanner
                2.让Scanner干活
         */

        //1.找到Scanner
        Scanner sc = new Scanner(System.in);

        //2.让Scanner干活
//        //键盘录入一个整数
//        int a = sc.nextInt();
//        System.out.println(a);
//
//        //键盘录入一个小数
//        double b = sc.nextDouble();
//        System.out.println(b);

        //键盘录入一个文本
        String c = sc.next();
        System.out.println(c);
    }
}
