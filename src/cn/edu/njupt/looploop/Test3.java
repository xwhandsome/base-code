package cn.edu.njupt.looploop;

public class Test3 {
    public static void main(String[] args) {
        /*
            打印平行四边形
             ******
            ******
           ******
            打印梯形
            **
           ****
          ******
            打印菱形
            *
           ***
          *****
         *******
          *****
           ***
            *
            打印空心菱形
            *
           * *
          *   *
         *     *
          *   *
           * *
            *
         */

        //打印平行四边形

        System.out.println("打印平行四边形");
        //方法1：补全
        //外循环：控制图形的行数
        for (int i = 1; i <= 3; i++) {

            //内循环：控制图形每一行打印多少*
            for (int j = i; j <= 2; j++){
                System.out.print(" ");
            }

            for (int j = 1; j <= 6; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("_______________________");

        //方法2：补全+分割
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <=3 ; j++) {
                System.out.print("*");
            }

            for (int j = i; j <= 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("_______________________");

        //打印梯形
        System.out.println("打印梯形");
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
        System.out.println("_______________________");
        //打印菱形
        System.out.println("打印菱形");
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 3; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 2; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print(" ");
            }

            for (int j = i; j <= 3; j++) {
                System.out.print("*");
            }

            for (int j = i; j <= 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("_______________________");
        //打印空心菱形
        System.out.println("打印空心菱形");
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 3; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            for (int j = 2; j <= i; j++) {
                System.out.print(" ");
            }

            for (int j = 3; j <= i; j++) {
                System.out.print(" ");
            }
            if (i >= 2 && i <= 4) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            for (int j = i; j <= 1; j++) {
                System.out.print(" ");
            }
            if (i >= 1 && i <= 2) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
