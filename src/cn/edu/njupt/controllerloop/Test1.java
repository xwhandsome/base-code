package cn.edu.njupt.controllerloop;

import java.util.Random;

public class Test1 {
    public static void main(String[] args) {

        Random r = new Random();
        // 生成随机数
        // 第一种写法：int n = r.nextInt(); 默认在int的取值范围中生成
        // 第二种写法：小括号写一个数字，表示随机数最大值，但是不包含这个数字
        // 第三种写法：（a, b） 表示随机数范围是[a, b)
        int number = r.nextInt(100) + 1;

        System.out.println(number);

    }
}
