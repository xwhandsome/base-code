package cn.edu.njupt.loopfor;

public class ForDemo6 {
    public static void main(String[] args) {
        /*
         有一串数字，从第三项开始，每一项的数字是前一项数字和前两项数字的和，请问第10项是多少？
         0，1，1，2，3，5，8，13，21，34，55
         */

        int a1 = 0;
        int a2 = 1;
        int mun = 0;


        for (int i = 3; i <= 10; i++) {
            mun = a1 + a2;
            a1 = a2;
            a2 = mun;
        }

        System.out.println(mun);
    }
}

