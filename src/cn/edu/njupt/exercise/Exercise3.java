package cn.edu.njupt.exercise;

public class Exercise3 {
    public static void main(String[] args) {
        // 合并正序数组，然后找出中位数

        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4};

        System.out.println(findMidianMergeArray(arr1, arr2));

    }

    public static double findMidianMergeArray(int[] arr1, int[] arr2){
        int[] arr3 = new int[arr1.length + arr2.length];

        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]){
                arr3[k++] = arr1[i++];
            }
            else{
                arr3[k++] = arr2[j++];
            }
        }
        while (i < arr1.length) {
            arr3[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            arr3[k++] = arr2[j++];
        }

        if (arr3.length % 2 == 0){
            int mid1 = arr3.length / 2 - 1;
            int mid2 = arr3.length / 2;
            return (arr3[mid1] + arr3[mid2]) / 2.0;
        }
        else{
            return arr3[arr3.length / 2];
        }


    }
}
