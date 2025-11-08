package cn.edu.njupt.controllerloop;

import java.util.Scanner;

public class BreakDemo3 {
    public static void main(String[] args) {
        /*
            键盘录入一个数，判断是否为质数
         */

        Scanner sc = new Scanner(System.in);
        int n = 0;
        int flag = 0;
        while (true) {
            System.out.println("请输入一个数：");
            n = sc.nextInt();
            if (n > 1) {
                break;
            } else {
                System.out.println("输入的数必须大于1");
            }
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.println("非质数");
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("质数");
        }
    }
}
