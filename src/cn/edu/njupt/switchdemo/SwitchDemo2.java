package cn.edu.njupt.switchdemo;

public class SwitchDemo2 {
    public static void main(String[] args) {
        /*
            switch的注意点：
            1.表达式，结果（字符/整数byte short int/枚举/字符串）
            2.case：被匹配的数，只能是真实的数据
            3.break：结束switch
            4.default：没有匹配的数，执行default后的代码
         */

        int numbre = 1;
        switch (numbre) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("输入的数字有误");
                break;
        }
    }
}
