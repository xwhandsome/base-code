package cn.edu.njupt.ifDemo;

public class IfDemo11 {
    public static void main(String[] args) {
        /*
            输入坐标，判断情况
            1.原点
            2.x轴
            3.y轴
            4.第1象限、第2象限、第3象限、第4象限
         */
        int x = 1;
        int y = 1;
        if (x == 0 && y == 0) {
            System.out.println("原点");
        } else if (x == 0) {
            System.out.println("x轴");
        } else if (y == 0) {
            System.out.println("y轴");
        } else if (x > 0 && y > 0) {
            System.out.println("第1象限");
        } else if (x < 0 && y > 0) {
            System.out.println("第2象限");
        }
        else if (x < 0 && y < 0) {
            System.out.println("第3象限");
        } else {
            System.out.println("第4象限");
        }
    }
}
