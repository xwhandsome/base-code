package cn.edu.njupt.ifDemo;

import java.util.Scanner;

public class IfDemo10 {
    public static void main(String[] args) {
        /*
            输入3个大小大于0的数字，判断可以构成什么三角形
            等边
            等腰
            直角
            普通
            无效
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字：");
        double a = sc.nextDouble();
        System.out.println("请输入第二个数字：");
        double b = sc.nextDouble();
        System.out.println("请输入第三个数字：");
        double c = sc.nextDouble();

        //判断,注意：如果有范围重叠的情况，小范围放在大范围之前
        if (a > 0 && b > 0 && c > 0) {
            if (a + b > c && a + c > b && b + c > a) {
                if (a == b && b == c) {
                    System.out.println("等边");
                }
                else if (a == b || b == c || a == c) {
                    System.out.println("等腰");
                }
                else if (a * a + b * b == c * c || b * b + c * c == a * a || a * a + c * c == b * b) {
                    System.out.println("直角");
                }
                else {
                    System.out.println("普通");
                }
            }
        }
        else {
            System.out.println("无效");
        }
    }
}
