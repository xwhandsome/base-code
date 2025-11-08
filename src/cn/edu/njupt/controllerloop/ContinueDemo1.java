package cn.edu.njupt.controllerloop;

public class ContinueDemo1 {
    public static void main(String[] args) {
        /*
            continue
                1.结束本次循环
                2.进入下一次循环
         */
        for (int i = 1; i <= 5; i++) {
            if (i == 3){
                continue;
            }
            System.out.println("i = " + i);
        }
    }
}
