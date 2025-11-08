package cn.edu.njupt.exercise;

import java.util.Random;

public class Exercise4 {
    public static void main(String[] args) {
        //5个学生会候选人，1000名同学投票

        //定义候选人数组
        int[] candidates = {0, 0, 0, 0, 0, 0};

        Random r = new Random();
        for (int i = 0; i < 1000; i++) {
            //随机数
            int vote = r.nextInt(0,6);
            candidates[vote]++;
        }

        for (int i = 1; i < candidates.length; i++) {
            System.out.println("第" + (i) + "个学生有" + candidates[i] + "票");
        }

        int maxIndex = 1;
        for (int i = 1; i < candidates.length; i++){
            if(candidates[i]>candidates[maxIndex]){
                maxIndex = i;
            }
        }

        System.out.println("第" + maxIndex + "个学生获得最多票数");
        System.out.println("没有投票的共有" + candidates[0] + "人");
        System.out.println("弃票率" + (candidates[0]/10.0) + "%");

    }
}
