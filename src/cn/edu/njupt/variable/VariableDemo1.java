package cn.edu.njupt.variable;

public class VariableDemo1 {
    public static void main(String[] args) {
        /*
        微信余额：0元
        支付宝余额：10元
        银行卡余额：20元
        问题一：现在一共有多少钱？
        问题二：微信收了10元红包，又发了2元，余额多少？
     */

        //定义一个变量记录微信余额
        double WXMoney = 0;
        //定义一个变量记录支付宝余额
        double ZFBMoney = 10;
        //定义一个变量记录银行卡余额
        double BankMoney = 20;

        //现在一共有多少钱？
        System.out.println("现在一共有" + (WXMoney + ZFBMoney + BankMoney) + '元');

        //微信收了10元红包，又发了2元，余额多少？
        WXMoney = WXMoney + 10;
        WXMoney = WXMoney - 2;
        System.out.println("微信余额" + WXMoney + '元');
    }
}
