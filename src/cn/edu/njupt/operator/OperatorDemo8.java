package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo8 {
    public static void main(String[] args) {
        /*
            1.键盘录入一个四位数，判断是否为回文数
            2.键盘录入一个两位整数，判断该整数是否是7的有缘数（包含7或者是7的倍数）
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个四位数：");
        int num = sc.nextInt();

        //判断回文数
        int ge = num % 10;
        int shi = num / 10 % 10;
        int bai = num / 100 % 10;
        int qian = num / 1000 % 10;

        if (ge == qian && shi == bai) {
            System.out.println("是回文数");
        } else {
            System.out.println("不是回文数");
        }
        System.out.println("--------------------------------");
        //判断7有缘数
        System.out.println("请输入一个整数：");
        int num2 = sc.nextInt();
        int ge2 = num2 % 10;
        int shi2 = num2 / 10;
        if (num2 % 7 == 0 || ge2 == 7 || shi2 == 7) {
            System.out.println("是7有缘数");
        } else {
            System.out.println("不是7有缘数");
        }

    }
}
