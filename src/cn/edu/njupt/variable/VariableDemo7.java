package cn.edu.njupt.variable;

import java.util.Scanner;

public class VariableDemo7 {
    public static void main(String[] args) {
        /*
            键盘输入两个数，求和
         */
        //找到Scanner
        Scanner sc = new Scanner(System.in);
        //录入第一个数
        System.out.println("请输入第一个数：");
        double num1 = sc.nextDouble();
        //录入第二个数
        System.out.println("请输入第二个数：");
        double num2 = sc.nextDouble();
        //求和
        double sum = num1 + num2;
        //打印结果
        System.out.println("两个数的和为：" + sum);

    }
}
