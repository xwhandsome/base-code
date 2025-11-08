package cn.edu.njupt.method;

public class MethodDemo5 {
    public static void main(String[] args) {
        //给两个长方形，判断那个长方形面积大

        //定义方法的小诀窍：
        //1.重复使用的独立功能是什么？
        //2.这个独立功能需要什么才能完成？
        //3.方法调用处是否需要这个结果继续做其他的事？

        double length1 = 10.1;
        double width1 = 5.1;

        double length2 = 9.1;
        double width2 = 6.1;

        double area1 = getArea(length1, width1);
        double area2 = getArea(length2, width2);

        if (area1 > area2){
            System.out.println("长方形1的面积大");
        }
        else if (area1 < area2){
            System.out.println("长方形2的面积大");
        }
        else{
            System.out.println("两个长方形面积一样");
        }

    }


    public static double getArea(double length, double width){
    double area = length * width;
    return area;
    }
}
