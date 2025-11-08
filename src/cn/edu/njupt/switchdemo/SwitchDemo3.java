package cn.edu.njupt.switchdemo;

public class SwitchDemo3 {
    public static void main(String[] args) {
        /*
            default的位置和省略
                位置：case和default的位置没有上下之分
                省略：default不写，亦可，没有输出
            case穿透：case穿透，即case后面的代码，会继续执行，直到遇到break
        */
        int numbre = 1;
        switch (numbre) {
            case 1:
                System.out.println("星期一");
            case 2:
                System.out.println("星期二");
            case 3:
                System.out.println("星期三");
            case 4:
                System.out.println("星期四");
            case 5:
                System.out.println("星期五");
            case 6:
                System.out.println("星期六");
            case 7:
                System.out.println("星期日");
        }
    }
}
