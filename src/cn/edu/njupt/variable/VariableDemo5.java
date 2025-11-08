package cn.edu.njupt.variable;

public class VariableDemo5 {
    public static void main(String[] args) {
        /*
            计算BMI：体重除以身高的平方
         */

        //定义体重
        double weight = 73.3;

        //定义身高
        double height = 1.76;

        //计算BMI
        double bmi = weight / (height * height);
        System.out.println(bmi);
        System.out.println("当前您的BMI=" + bmi);

        //扩展，当前身高的标准BMI下的最大体重
        double maxWeight = height * height * 23.9;
        System.out.println(maxWeight);
        System.out.println("最大体重为" + maxWeight + "kg");
    }
}
