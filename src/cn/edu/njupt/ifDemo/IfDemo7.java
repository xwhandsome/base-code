package cn.edu.njupt.ifDemo;

public class IfDemo7 {
    public static void main(String[] args) {
        /*
            充卡赠送余额
            充1000送200
            充2000送500
            充3000送700
            充5000送1300
            充10000送2500
         */
        int money = 5000;
        if (money >= 1000 && money < 2000) {
            System.out.println("送200，最终余额" + (money + 200));
        } else if (money >= 2000 && money < 3000) {
            System.out.println("送500，最终余额" + (money + 500));
        } else if (money >= 3000 && money < 5000) {
            System.out.println("送700，最终余额" + (money + 700));
        } else if (money >= 5000 && money < 10000) {
            System.out.println("送1300，最终余额" + (money + 1300));
        } else if (money >= 10000) {
            System.out.println("送2500，最终余额" + (money + 2500));
        } else {
            System.out.println("没有送");
        }
    }
}
