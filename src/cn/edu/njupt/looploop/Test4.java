package cn.edu.njupt.looploop;

public class Test4 {
    public static void main(String[] args) {
        /*
            九九乘法表
         */

        for(int i = 1; i <= 9; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j + "*" + i + "=" + i * j + "\t");//\ts 是一个制表符
            }
            System.out.println();
        }
    }
}
