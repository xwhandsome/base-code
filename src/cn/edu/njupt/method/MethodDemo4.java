package cn.edu.njupt.method;

public class MethodDemo4 {
    public static void main(String[] args) {
        //打印99乘法表

        printMultiTable();
    }

    // 没有参数的方法，调用时实参也是空着的。
    public static void printMultiTable(){
        for (int i = 1; i <= 9; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(j + "*" + i + "=" + i*j + "\t");
            }
            System.out.println();
        }
    }
}
