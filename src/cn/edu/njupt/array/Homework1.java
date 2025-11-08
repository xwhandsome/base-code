package cn.edu.njupt.array;

public class Homework1 {
    public static void main(String[] args) {
        //给一个整数数组nums和目标整数target，求nums中元素和为target的元素的索引

        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 10;
        //输出第一组满足的情况
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println("[" + i + "," + j + "]");
                    count++;
                    break;
                }
            }
            if (count > 0) {
                break;
            }
        }

        System.out.println("------------------------------------------------");
        //输出所有组满足的情况
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println("[" + i + "," + j + "]");
                }
            }
        }
    }
}
