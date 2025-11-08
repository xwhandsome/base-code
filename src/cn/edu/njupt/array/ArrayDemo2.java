package cn.edu.njupt.array;

public class ArrayDemo2 {
    public static void main(String[] args) {
        /*
            数组的访问
         */

        int[] arr = {1, 2, 3, 4, 5};

        int a = arr[0];
        System.out.println(arr[0]);
        System.out.println(a);

        arr[2] = 100;
        System.out.println(arr[2]);
    }
}
