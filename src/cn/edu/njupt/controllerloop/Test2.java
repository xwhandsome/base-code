package cn.edu.njupt.controllerloop;

import java.util.Random;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*
            猜数字
         */

        Random r = new Random();
        int number = r.nextInt(100) + 1;
        System.out.println(number);

        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入数字：");
            int guessNumber  = sc.nextInt();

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
        }
    }
}
