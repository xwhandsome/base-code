package cn.edu.njupt.array;

public class Test5 {
    public static void main(String[] args) {
        // 递增的有序数组，去除其中重复的元素

        // 快慢指针
        int[] arr = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3};

        int slow = 0;
        int fast = 1;

        while (fast < arr.length) {
            if (arr[slow] != arr[fast]) {
                slow++;
                arr[slow] = arr[fast];
            }
            fast++;
        }
        for (int i = 0; i <= slow; i++)
            System.out.print(arr[i] + " ");
    }
}
