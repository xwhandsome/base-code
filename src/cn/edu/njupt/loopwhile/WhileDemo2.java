package cn.edu.njupt.loopwhile;

public class WhileDemo2 {
    public static void main(String[] args) {
        /*
            1.利用while循环，实现投资计算：
            存入10w，每年复利1.7%，多少年后本金翻倍
         */

        double money = 100000;
        int i = 1;
        while (money < 200000){
            money = money * 1.017;
            System.out.println("第" + i + "年后，余额为：" + money);
            i++;
        }
    }
}
