package cn.edu.njupt.ifDemo;

import java.util.Scanner;

public class IfDemo4 {
    public static void main(String[] args) {
        /*
            小明在买外卖，多家平台对比
            已知：
                1. 京东：全场9折
                2. 淘宝：满30减10
            请问：
                1.小明买50块的烧烤，那家更划算？
                2.价格键入
         */
        Scanner sc = new Scanner(System.in);
        int XmPrice = 50;
        double jdPrice = XmPrice * 0.9;
        double tbPrice = XmPrice >= 30 ? XmPrice - 10 : XmPrice;
        if (jdPrice < tbPrice)
            System.out.println("京东更划算");
        else
            System.out.println("淘宝更划算");

        System.out.println("价格键入");
        int MyPrice = sc.nextInt();
        jdPrice = MyPrice * 0.9;
        tbPrice = MyPrice >= 30 ? MyPrice - 10 : MyPrice;
        if (jdPrice < tbPrice)
            System.out.println("京东更划算");
        else
            System.out.println("淘宝更划算");
    }
}
