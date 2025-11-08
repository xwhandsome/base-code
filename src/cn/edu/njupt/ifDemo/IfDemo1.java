package cn.edu.njupt.ifDemo;

public class IfDemo1 {
    public static void main(String[] args) {
        /*
            定义一个变量表示人的体温，如果体温高于37.5，则打印“发烧”
         */

        double BodyTemperature = 36.5;
        if (BodyTemperature > 37.5){
            System.out.println("发烧");
        }
        else {
            System.out.println("正常");
        }
    }
}
