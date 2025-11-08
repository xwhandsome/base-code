package cn.edu.njupt.loopwhile;

public class WhileDemo3 {
    public static void main(String[] args) {
        /*
            纸张0.1mm折叠，超过珠峰8848.86m=8848860mm
         */

        double i = 0.1;
        int count = 0;
        while (i < 8848860){
            i = i * 2;
            count++;
            System.out.println("第" + count + "次折叠，高度为：" + i + "mm");
        }
    }
}
