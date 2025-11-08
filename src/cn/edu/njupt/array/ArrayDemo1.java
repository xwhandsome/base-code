package cn.edu.njupt.array;

public class ArrayDemo1 {
    public static void main(String[] args) {
        /*
            数组的静态初始化：
                1.定义数组存储3位同学的年龄
                2.定义数组存储3位同学的身高
                3.定义数组存储3位同学的姓名

            静态初始化
                数据类型[] 数组名 = {元素1,元素2,元素3};
         */

        int[] ageArr = {18,19,20};
        double[] heightArr = {1.75,1.68,1.69};
        String[] nameArr = {"小王","小李","小张"};

        for (int i = 0; i < ageArr.length; i++){
            System.out.println("年龄：" + ageArr[i] + "，身高：" + heightArr[i] + "，姓名：" + nameArr[i]);
        }

    }
}
