package cn.edu.njupt.method;

import java.util.Scanner;

public class HomeWork2 {
    public static void main(String[] args) {
        // 录入10名同学的成绩，存入数组
        int[] scores = new int[10];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < scores.length;) {
            System.out.println("请输入第" + (i+1) + "个同学的得分：");
            int score = sc.nextInt();
            if (score>=0 && score<=100){
                scores[i] = score;
                i++;
            }
            else{
                System.out.println("成绩无效，请重新输入：");
            }
        }

        System.out.println("及格率为：" + (double)passNumber(scores)/scores.length*100 + "%");
        System.out.println("平均分为：" + sum(scores)/scores.length);
        System.out.println("最高分为：" + max(scores));
    }

    public static int passNumber(int[] arr){
        int passNum = 0;
        for (int i = 0; i < arr.length; i++){
            if (arr[i]>=60){
                passNum++;
            }
        }
        return passNum;
    }

    public static int sum(int[] arr){
        int sum1 = 0;
        for (int i = 0; i < arr.length; i++) {
            sum1 += arr[i];
        }
        return sum1;
    }

    public static int max(int[] arr){
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}
