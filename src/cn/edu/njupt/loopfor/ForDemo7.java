package cn.edu.njupt.loopfor;

public class ForDemo7 {
    public static void main(String[] args) {
        /*
         求前n项和：
         S(n) = 1 - 2 + 3 - 4 + ...
         */

        int n = 10;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum -= i;
            } else {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
