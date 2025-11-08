package cn.edu.njupt.loopfor;

import java.util.Scanner;

public class ForDemo5 {
    public static void main(String[] args) {
        /*
         一个范围，统计这个范围中既能被3整除，也能被5整除的数字的个数
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个范围：");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int min = a < b ? a : b;
        int max = a > b ? a : b;

        int count = 0;
        for (int i = min; i <= max; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                count++;
            }
        }
        System.out.println("个数是：" + count);
    }
}
