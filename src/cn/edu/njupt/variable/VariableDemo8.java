package cn.edu.njupt.variable;

import java.util.Scanner;

public class VariableDemo8 {
    public static void main(String[] args) {
        /*
         * 键盘录入身高体重，求和BMI
         */

        //找到Scanner
        Scanner sc = new Scanner(System.in);

        //输入身高：
        System.out.println("请输入身高：");
        double height = sc.nextDouble();

        //输入体重：
        System.out.println("请输入体重：");
        double weight = sc.nextDouble();

        //求BMI
        double bmi = weight / (height * height);
        System.out.println("BMI为：" + bmi);

    }
}
