package cn.edu.njupt.ifDemo;

public class IfDemo8 {
    public static void main(String[] args) {
        /*
            输入身高体重，计算BMI，判断体型
         */
        double weight = 73.3;
        double height = 1.76;
        double bmi = weight / (height * height);
        System.out.println("BMI=" + bmi);
        if (bmi < 18.5) {
            System.out.println("消瘦");
        } else if (bmi < 23.9) {
            System.out.println("正常");
        } else if (bmi < 26.9) {
            System.out.println("肥胖");
        } else if (bmi < 29.9) {
            System.out.println("严重肥胖");
        } else {
            System.out.println(" severely obese");
        }
    }
}
