package cn.edu.njupt.array;

public class Test2 {
    public static void main(String[] args) {
        int[] arr = {33, 5, 22, 44, 55};

        // max的值一定是数组里的值
        int max = arr[0];

        int min = arr[0];

        for (int i = 1; i < arr.length; i++){
            if (max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println("max:" + max);

        for (int i = 1; i < arr.length; i++){
            if (min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println("min:" + min);
    }
}
