package cn.edu.njupt.array;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        // 定义数组
        int[] arr = {33,5,22,44,55,33};

        // 键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要查找的元素：");
        int number = sc.nextInt();

        // flag
        boolean flag = false;

        // 查找数字是否在数组中
        for (int i = 0; i < arr.length; i++) {
            if (number == arr[i]){
                System.out.println("找到了，索引为：" + i);
                flag = true;
                break;
            }
        }
        if (!flag){
            System.out.println("没有找到");
        }
    }
}
