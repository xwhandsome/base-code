package cn.edu.njupt.operator;

import java.util.Scanner;

public class OperatorDemo3 {
    public static void main(String[] args) {
        /*
            给定秒数，将其转化为对应的小时、分钟和秒数，使得总时间不变，分钟和秒数小于60
         */

        Scanner sc = new Scanner(System.in);
        //输入时间秒数
        System.out.println("请输入时间秒数：");
        int time = sc.nextInt();
        //求小时数
        int hour = time / 3600;
        //求分钟数
        int minute = time % 3600 / 60;
        //求秒数
        int second = time % 60;
        //打印结果
        System.out.println("时间是：" + hour + ":" + minute + ":" + second);
    }
}
