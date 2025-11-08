package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo2 {
    public static void main(String[] args) {
        /*
            键盘录入三位数，获取个位、十位、百位
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int num = sc.nextInt();
        //获取各位
        int ge = num % 10;
        //获取十位
        int shi = num / 10 % 10;
        //获取百位
        int bai = num / 100;
        System.out.println("个位：" + ge);
        System.out.println("十位：" + shi);
        System.out.println("百位：" + bai);
    }
}
