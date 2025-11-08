package cn.edu.njupt.ifDemo;

import java.util.Scanner;

public class IfDemo2 {
    public static void main(String[] args) {
        /*
            初始最大生命值：200，受到X点伤害，技能恢复Y点血，X和Y键入
            假设，游戏人物不会死亡，最少1点生命值
            问：最终生命值是多少
         */
        int life = 200;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入受到的伤害X");
        int x = sc.nextInt();
        System.out.println("请输入技能恢复的Y");
        int y = sc.nextInt();

//        if (life-x <= 0){
//            life = 1;
//            life = life + y;
//            if (life > 200) {
//                life = 200;
//                System.out.println("最终生命值是："+ life);
//            }
//            else {
//                System.out.println("最终生命值是：" + life);
//            }
//        }
//        else {
//            life = life - x + y;
//            if (life > 200){
//                life = 200;
//                System.out.println("最终生命值是："+ life);
//            }
//            else {
//                System.out.println("最终生命值是：" + life);
//            }
//        }

        life = life - x;
        if (life <= 0) {
            life = 1;
        }

        life = life + y;
        if (life > 200) {
            life = 200;
        }
        System.out.println("最终生命值是：" + life);
    }
}
