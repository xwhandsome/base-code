package cn.edu.njupt.ifDemo;

public class IfDemo3 {
    public static void main(String[] args) {
        /*
            定义一个小数表示好感度，如果好感度大于50，则打印“一般”，如果好感度高于70，则打印“喜欢”，如果好感度高于90，则打印“超级喜欢”
         */
        double love = 80;

        if (love <= 0 || love > 100) {
            System.out.println("好感度出错");
        }
        if (love > 50 && love <= 70) {
            System.out.println("一般");
        } else if (love > 70 && love <= 90) {
            System.out.println("喜欢");
        } else if (love > 90) {
            System.out.println("超级喜欢");
        }
    }
}
