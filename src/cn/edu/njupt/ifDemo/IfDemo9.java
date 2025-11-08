package cn.edu.njupt.ifDemo;

public class IfDemo9 {
    public static void main(String[] args) {
        /*
            算电费：阶梯计费
            1.【0-100】度   0.5元/度
            2.【101-200】度 0.8元/度
            3.【>200】度    1.2元/度

            usage为用电量
            cost为电费
         */

        int usage = 150;
        double cost = 0;
        if (usage >= 0 && usage <= 100) {
            cost = usage * 0.5;
        } else if (usage > 100 && usage <= 200) {
            cost =100 * 0.5 + (usage-100) * 0.8;
        } else {
            cost = 100 * 0.5 + 100 * 0.8 + (usage-200) * 1.2;
        }
        System.out.println("电费为：" + cost);
    }
}
