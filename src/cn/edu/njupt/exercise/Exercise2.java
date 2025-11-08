package cn.edu.njupt.exercise;

import java.util.Random;

public class Exercise2 {
    public static void main(String[] args) {
        // 给两个整数M和N，M表示红包的总额，N表示红包的个数
        // 现在有N个红包，每个红包的额面值都是随机的，每个人最少0.01

        //定义红包金额和人数
        int M = 10000;
        int N = 6;

        // 判断红包金额够不够
        if (M < N){
            System.out.println("红包金额不够");
        }
        else{
            Random r = new Random();
            for (int i = 1; i < N; i++){
                // M-(N-i) 代表给后面的人留0.01
                // +1 保证至少0.01
                int myMoney =r.nextInt(M-(N-i)) + 1;

                M = M - myMoney;

                System.out.println("第" + i + "个人抢到的红包为：" + myMoney + "分");
            }

            System.out.println("最后一个人抢到的红包为：" + M + "分");
        }
    }
}
