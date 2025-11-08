package cn.edu.njupt.method;

import java.util.Scanner;

public class HomeWork1 {
    public static void main(String[] args) {
        //键盘键入5个整数存入数组
        int[] arr = new int[5];
        for (int i = 0; i < arr.length;) {
            System.out.println("请输入第" + (i+1) + "个得分：");
            Scanner sc = new Scanner(System.in);
            int score = sc.nextInt();
            if (score>=0 && score<=100) {
                arr[i] = score;
                i++;
            }
            else {
                System.out.println("输入的得分有误，请重新输入：");
            }
        }

        System.out.println("最大值为：" + max(arr));
        System.out.println("最小值为：" + min(arr));
        System.out.println("总分为：" + sum(arr));
        System.out.println("去掉一个最高分和最低分，平均分为：" + (sum(arr)-max(arr)-min(arr))/(arr.length-2));
    }

    public static int max(int arr[]){
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int min(int arr[]){
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int sum(int arr[]){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
