package cn.edu.njupt.loopwhile;

public class WhileDemo4 {
    public static void main(String[] args) {
        /*
            给出整数，计算位数和
         */

        int num = -305;
        int sum = 0;

        if (num < 0) {
            num = -num;
        }

        while (num != 0) {
            int ge = num % 10;
            num = num / 10;
            sum = sum + ge;
        }
        System.out.println(sum);
    }
}
