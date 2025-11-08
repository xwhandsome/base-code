package cn.edu.njupt.switchdemo;

public class SwitchDemo5 {
    public static void main(String[] args) {
        /*
            switch新特性：
            1.箭头标签
            2.case后面可以写多个值
            3.switch可以有运行结果
            4.yield关键字
         */

//        int number = 5;
//        String result = switch (number) {
//            case 1, 2 -> "一";
//            case 3 -> "二";
//            case 4, 5 -> "三";
//            default -> "四";
//        };
//
//        // 如果下面，要继续使用switch的结果，就无法操作
//        System.out.println(result);

        //switch模拟计算器
        int a = 10;
        int b = 20;
        String operator = "-";

        int result = switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0;
        };

        System.out.println(result);
    }
}
