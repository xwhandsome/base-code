package cn.edu.njupt.exercise;

public class Exercise1 {
     public static void main(String[] args) {
        // 给一个数组nums和一个值val，删除所有数值等于val的元素

        // nums = [0,1,2,2,3,0,4,2], val = 2
        int[] nums = {0,1,2,2,3,0,4,2};
        int val = 2;

        // 慢指针
        int slow = 0;

        for (int i=0; i<nums.length; i++){
            if (nums[i]!=val){
                nums[slow] = nums[i];
                slow++;
            }
        }

        for (int i=0; i<slow; i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println("有效个数为：" + slow);

    }
}
