package cn.edu.njupt.ifDemo;

public class IfDemo6 {
    public static void main(String[] args) {
        /*
            PDD有很多不同的优惠券
            1.满10减8
            2.满50减30
            3.满100减50
            4.满200减90

            会员卡：全场8折
            会员卡和优惠券不能同时使用，最优惠的价格是多少
         */
        int price = 200;
        int YhqPrice = 0;
        double YhkPrice = price * 0.8;

        if (price >= 200) {
            YhqPrice = price - 90;
        } else if (price >= 100 && price < 200) {
            price = price - 50;
        } else if (price >= 50 && price < 100) {
            YhqPrice = price - 30;
        } else if (price >= 10 && price < 50) {
            YhqPrice = price - 8;
        }

        if (YhqPrice > YhkPrice) {
            System.out.println("会员卡更优惠，为：" + YhkPrice);
        } else {
            System.out.println("优惠券更优惠，为：" + YhqPrice);
        }

        //少付的钱
        double discount = 0;
        if (price >= 200) {
            discount =  90;
        } else if (price >= 100 && price < 200) {
            discount =  50;
        } else if (price >= 50 && price < 100) {
            discount =  30;
        } else if (price >= 10 && price < 50) {
            discount =  8;
        }

        if (discount > price * 0.2) {
            System.out.println("优惠券更优惠，为：" + (price-discount));
        }
        else {
            System.out.println("会员卡更优惠，为：" + (price*0.8));
        }
    }
}
