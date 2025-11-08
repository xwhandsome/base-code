package cn.edu.njupt.controllerloop;

import java.util.Random;
import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        /*
            猜数字
            保底机制
            小保底：3次没猜中，提示用户猜的范围 ±5
            大保底：10次没猜中，直接提示猜对
         */

        Random r = new Random();
        int number = r.nextInt(100) + 1;
        System.out.println(number);
        int count = 0;

        while (true) {
            count++;
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入数字：");
            int guessNumber  = sc.nextInt();

            if(count == 10){
                //大保底
                System.out.println("大保底，猜对了，数字是：" + number);
                break;
            }

            //比较大小
            if(guessNumber > number){
                System.out.println("猜的数字太大了");
            }else if(guessNumber < number){
                System.out.println("猜的数字太小了");
            }else{
                System.out.println("恭喜你猜对了");
                //猜中了，循环结束
                break;
            }

            if(count % 3 == 0){
                //小保底
                System.out.println("小保底：提示±5的范围");
                System.out.println((number-5) + "~" + (number+5));
            }
        }
    }
}
