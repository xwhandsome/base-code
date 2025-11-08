package cn.edu.njupt.looploop;

public class Test1 {
    public static void main(String[] args) {
        /*
            打印4行5列的*
         */

        for (int i = 1; i <= 4; i++){
            for (int j = 1; j <= 5; j++){
                System.out.print("*");
            }
            //System.out.println(); 换行.System.out.print(); 不换行
            System.out.println();
        }
    }
}

