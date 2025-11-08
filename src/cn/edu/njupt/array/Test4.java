package cn.edu.njupt.array;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
        //获取10个0-100之间的随机数存入数组

        int[] arr = new int[10];
        Random r = new Random();

        for (int i = 1; i < arr.length; ) {
            int num = r.nextInt(100) + 1;

            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (num == arr[j]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                arr[i] = num;
                // i++ 的位置
                i++;
            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
