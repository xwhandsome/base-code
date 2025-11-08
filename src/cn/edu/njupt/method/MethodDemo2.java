package cn.edu.njupt.method;

import java.util.Random;

public class MethodDemo2 {
    public static void main(String[] args) {
        //获取10个0-100之间的随机数存入数组

        int[] arr = new int[10];
        Random r = new Random();

        for (int i = 1; i < arr.length; ) {
            int num = r.nextInt(100) + 1;

            boolean flag = contains(num, arr);

            if (!flag) {
                arr[i] = num;
                // i++ 的位置
                i++;
            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    //定义一个方法，判断num在数组中是否存在
    public static boolean contains(int num, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                // 如果遇到符合条件，直接返回true
                return true;
            }
        }
        return false;
    }
}
