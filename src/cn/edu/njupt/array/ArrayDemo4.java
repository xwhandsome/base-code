package cn.edu.njupt.array;

import java.util.Scanner;

public class ArrayDemo4 {
    public static void main(String[] args) {
        /*
            动态初始化数组
            int[] arr = new int[5];
            数据类型[] 数组名 = new 数据类型[数组的长度];
         */

        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.println("请输入第" + (i + 1) + "个元素：");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
