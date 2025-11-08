package cn.edu.njupt.ifDemo;

import java.util.Scanner;

public class IfDemo5 {
    public static void main(String[] args) {
        /*
            卡拉兹函数定义如下：
            1. 输入一个正整数n
            2. 如果n为奇数，则返回f(n)=3n+1
            3. 如果n为偶数，则返回f(n)=n/2
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个正整数：");
        int n = sc.nextInt();
        if (n%2 != 0)
            System.out.println("f(n)=" + (3*n+1));
        else
            System.out.println("f(n)=" + n/2);
    }
}
