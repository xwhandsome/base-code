package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //大写字母转小写字母
        System.out.println("输入一个大写字母：");
        char ch = sc.next().charAt(0);
        //(char)强制转换
        System.out.println((char)(ch + 32));
    }
}
