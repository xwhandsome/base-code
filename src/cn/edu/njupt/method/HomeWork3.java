package cn.edu.njupt.method;

import java.util.Scanner;

public class HomeWork3 {
    public static void main(String[] args) {
        //录入快递重量
        double weight = 0;
        System.out.println("请输入快递重量：");
        Scanner sc = new Scanner(System.in);
        while (true){
            weight = sc.nextInt();
            if(weight>0){
                break;
            }
            System.out.println("输入的数字有误，请重新输入：");
        }
        if (weight<=1){
            System.out.println("快递价格：" + getPrice1(weight));
        }
        else if (weight>1 && weight<=6){
            System.out.println("快递价格：" + getPrice2(weight));
        }
        else {
            System.out.println("快递价格：" + getPrice3(weight));
        }
    }

    public static double getPrice1(double weight){
        double price = 0;
        price = 10;
        return price;
    }

    public static double getPrice2(double weight){
        double price = 0;
        price = 10 + (weight-1) * 2;
        return price;
    }

    public static double getPrice3(double weight){
        double price = 0;
        price = 10 + 5*2 + (weight-6) * 1.5;
        return price;
    }
}
