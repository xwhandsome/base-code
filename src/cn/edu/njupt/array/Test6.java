package cn.edu.njupt.array;

public class Test6 {
    public static void main(String[] args) {
        //给一个递增有序数组，查找一个数，返回索引
        int[] arr = {1, 3, 5, 6};
        int target = 7;
        int counrt = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println(i);
                counrt++;
                break;
            }
            else if (arr[i] > target && arr[i-1] < target) {
                System.out.println(i);
                counrt++;
                break;
            }
        }
        if (counrt == 0) {
            System.out.println(arr.length);
        }
    }
}
