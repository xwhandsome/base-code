package cn.edu.njupt.method;

public class MethodDemo3 {
    public static void main(String[] args) {
        //定义一个方法遍历数组
        //格式如下:[1，2，3，4，5]

        int[] arr = {1, 2, 3, 4, 5};

        // 调用方法遍历
        printArray(arr);


    }

    public static void printArray(int[] arr){
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i]);
            }
            else {
                System.out.print(arr[i] + ", ");
            }
        }
        System.out.print("]");
    }

}


