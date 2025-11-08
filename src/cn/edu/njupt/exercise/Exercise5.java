package cn.edu.njupt.exercise;

public class Exercise5 {
    public static void main(String[] args) {
        //接雨水问题

        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};

        // 从左往右看柱子高度总和
        int[] leftMax = new int[arr.length];

        // 从右往左看柱子高度总和
        int[] rightMax = new int[arr.length];

        // 定义第三方变量
        int temp = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (temp > arr[i]){
                leftMax[i] = temp;
            }else {
                leftMax[i] = arr[i];
                temp = arr[i];
            }
        }

        temp = arr[arr.length - 1];

        for (int i = arr.length - 1; i >= 0; i--) {
            if (temp > arr[i]){
                rightMax[i] = temp;
            }else {
                rightMax[i] = arr[i];
                temp = arr[i];
            }
        }

        // 取交集
        int[] result = new int[arr.length];

        for (int i = 0; i < result.length; i++) {
            result[i] = Math.min(leftMax[i], rightMax[i]);
        }

        // 求和
        int sum = 0;
        for (int i = 0; i < result.length; i++) {
                sum = sum + result[i];
            }

        for (int i = 0; i < arr.length; i++) {
            sum = sum - arr[i];
        }

        System.out.println(sum);

    }
}

