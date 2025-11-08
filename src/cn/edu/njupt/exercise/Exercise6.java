package cn.edu.njupt.exercise;

import java.util.Random;
import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {
        /*
            大乐透
            规则：
            前区：1~35选5个号码(唯一)
            后区：1~12选2个号码(唯一)

            一等奖：5+2
            二等奖：5+1
            三等奖：5+0/4+2
            四等奖：4+1/3+2
            五等奖：4+0/3+1/2+2
            六等奖：3+0/1+2/2+1/0+2
         */

//        //生成中奖号码：
//        Random r = new Random();
//        int[] winNums = new int[7];
//        boolean flag1 = true;
//        boolean flag2 = true;
//
//        for (int i = 0; i < 5;) {
//            flag1 = true;
//            int winNum = r.nextInt(35) + 1;
//            for (int j = 0; j < i; j++){
//                if (winNum == winNums[j]){
//                    flag1 = false;
//                    break;
//                }
//            }
//            if (flag1){
//                winNums[i] = winNum;
//                i++;
//            }
//        }
//
//        for (int i = 0; i < 2;) {
//            flag2 = true;
//            int winNum = r.nextInt(12) + 1;
//            for (int j = 0; j < i; j++){
//                if (winNum == winNums[5+j]){
//                    flag2 = false;
//                    break;
//                }
//            }
//            if (flag2){
//                winNums[5+i] = winNum;
//                i++;
//            }
//        }
//
//        System.out.println("中奖号码为：");
//        for (int i = 0; i < winNums.length; i++) {
//            System.out.print(winNums[i] + " ");
//        }

        // 生成中奖号码
        int[] winNums = creatWinNums();
        printNums(winNums);

        // 输入用户号码
        int[] userNums = buyNums();
        printNums(userNums);

        // 判断中奖情况
        checkNums(winNums,userNums);
    }

    public static int[] creatWinNums(){
        int[] winNums = new int[7];

        Random r = new Random();
        for (int i = 0; i < 5;) {
            int winNum = r.nextInt(35) + 1;
            //判断是否重复
            boolean flag = contains(winNum,winNums,0,4);
            if (!flag){
                winNums[i] = winNum;
                i++;
            }
        }

        for (int i = 0; i < 2;) {
            int winNum = r.nextInt(12) + 1;
            boolean flag = contains(winNum,winNums,5,6);
            if (!flag){
                winNums[5+i] = winNum;
                i++;
            }
        }
        return winNums;
    }

    public static boolean contains(int number,int[] winNums,int startIndex,int endIndex){
        for (int i = startIndex; i <= endIndex; i++) {
            if (number == winNums[i]){
                return true;
            }
        }
        return false;
    }

    public static int[] buyNums(){
        // 输入用户号码
        int[] userNums = new int[7];

        Scanner s = new Scanner(System.in);
        // 买前区
        System.out.println("请输入前五注：");
        for (int i = 0; i < 5;) {
            System.out.println("请输入第" + (i + 1) + "个号码：");
            int userNum = s.nextInt();
            boolean flag = contains(userNum,userNums,0,4);
            if (userNum < 1 || userNum > 35){
                System.out.println("输入的号码有误，请重新输入：");
                continue;
            }

            if (flag){
                System.out.println("输入的号码重复，请重新输入：");
                continue;
            }

            userNums[i] = userNum;
            i++;
        }
        // 买后区
        System.out.println("请输入后两注：");
        for (int i = 0; i < 2;) {
            System.out.println("请输入第" + (i + 1) + "个号码：");
            int userNum = s.nextInt();
            boolean flag = contains(userNum,userNums,5,6);
            if (userNum < 1 || userNum > 12){
                System.out.println("输入的号码有误，请重新输入：");
                continue;
            }
            if (flag){
                System.out.println("输入的号码重复，请重新输入：");
                continue;
            }
            userNums[5+i] = userNum;
            i++;
        }

        return userNums;
    }

    public static void checkNums(int[] winNums,int[] userNums){
        int count1 = getCount(winNums,userNums,0,4);

        int count2 = getCount(winNums,userNums,5,6);

        //判断中了几等奖
        if (count1 == 5 && count2 == 2)
            System.out.println("恭喜，中奖了一等奖！");
        else if (count1 == 5 && count2 == 1)
            System.out.println("恭喜，中奖了二等奖！");
        else if (count1 == 5 && count2 == 0 || count1 == 4 && count2 == 2)
            System.out.println("恭喜，中奖了三等奖！");
        else if (count1 == 4 && count2 == 1 || count1 == 3 && count2 == 2)
            System.out.println("恭喜，中奖了四等奖！");
        else if (count1 == 4 && count2 == 0 || count1 == 3 && count2 == 1 || count1 == 2 && count2 == 2)
            System.out.println("恭喜，中奖了五等奖！");
        else if (count1 == 3 && count2 == 0 || count1 == 2 && count2 == 1 || count1 == 1 && count2 == 2 || count1 == 0 && count2 == 2)
            System.out.println("恭喜，中奖了六等奖！");
        else
            System.out.println("未中奖！");

    }

    public static int getCount(int[] winNums,int[] userNums, int startIndex, int endIndex){
        int count = 0;
        for (int i = startIndex; i <= endIndex; i++) {
            boolean flag = contains(userNums[i], winNums, startIndex, endIndex);
            if (flag){
                count++;
            }
        }
        return count;
    }

    public static void printNums(int[] nums){
        System.out.print("[");
        for (int i = 0; i < nums.length; i++) {
            if (i == nums.length - 1){
                System.out.print(nums[i]);
                break;
            }
            System.out.print(nums[i] + ", ");
        }
        System.out.println("]");
    }
}
