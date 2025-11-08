package cn.edu.njupt.controllerloop;

public class BreakDemo1 {
    public static void main(String[] args) {
        /*
            1.利用break语句，实现1-100求和
         */
        //循环快速生成方式：fori + 回车
        for (int i = 1; i <= 100; i++) {
            if (i == 15){
                break;
            }
            System.out.println(i);
        }
    }
}
