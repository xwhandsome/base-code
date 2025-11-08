package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo6 {
    public static void main(String[] args) {
        /*
            练习1.键入你和好基友的身高，比一比谁更高

            练习2.键入三位数、判断是否能被3整除
         */

        //练习1
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的身高：");
        double myHeight = sc.nextDouble();
        System.out.println("请输入你的朋友身高：");
        double friendHeight = sc.nextDouble();
        if (myHeight > friendHeight) {
            System.out.println("你高");
        } else {
            System.out.println("你没有你朋友高，多喝牛奶");
        }

        //练习2
        System.out.println("请输入一个三位数：");
        int num = sc.nextInt();
        if (num % 3 == 0) {
            System.out.println("能被3整除");
        } else {
            System.out.println("不能被3整除");
        }
    }
}
