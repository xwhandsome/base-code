package cn.edu.njupt.method;

public class MethodDemo1 {
    public static void main(String[] args) {
        /*  public static 返回值类型 方法名(参数列表){
                方法体;
                return 返回值;
            }

            方法之间是平级关系
            方法需要调用，格式：方法名(参数列表)
        */

        int add = getSum(10,20);
        System.out.println(add);
    }

    public static int getSum(int a, int b){
        int sum = a + b;
        return sum;
    }
}
