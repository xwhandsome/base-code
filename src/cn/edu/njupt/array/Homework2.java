package cn.edu.njupt.array;

public class Homework2 {
    public static void main(String[] args) {
        //合并有序数组
        int[] a = {1, 3, 5, 7, 9};
        int[] b = {2, 4, 6, 8, 10};
        int[] c = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]){
                c[k++] = a[i++];
            }
            else{
                c[k++] = b[j++];
            }
        }

        // 如果 arr1 还有剩余元素，全部复制到结果数组
        while (i < a.length) {
            c[k++] = a[i++];
        }

        // 如果 arr2 还有剩余元素，全部复制到结果数组
        while (j < b.length) {
            c[k++] = b[j++];
        }

        for (int m = 0; m < c.length; m++) {
            System.out.print(c[m] + " ");
        }
    }
}
