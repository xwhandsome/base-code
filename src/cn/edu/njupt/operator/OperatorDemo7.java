package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo7 {
    public static void main(String[] args) {
        /*
            练习1：键盘录入一个整数，判断该整数是否在1~10之间
            练习2：键盘录入一个整数，判断该整数是否不在1~10之间
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int number = sc.nextInt();
        if (number >= 1 && number <= 10) {
            System.out.println("该整数在1~10之间");
        } else {
            System.out.println("该整数不在1~10之间");
        }
    }

}
