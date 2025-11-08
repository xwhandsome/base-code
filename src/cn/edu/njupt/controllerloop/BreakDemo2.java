package cn.edu.njupt.controllerloop;

import java.util.Scanner;

public class BreakDemo2 {
    public static void main(String[] args) {
        /*
            初始最大生命值：200，受到X点伤害，技能恢复Y点血，X和Y键入
            假设，游戏人物不会死亡，最少1点生命值
            问：最终生命值是多少
         */
        int life = 200;
        int x = 0;
        int y = 0;

        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("请输入受到的伤害X");
            x = sc.nextInt();
            if (x >= 0){
                break;
            }
            else{
                System.out.println("输入的伤害不能小于0");
            }
        }

        while (true){
            System.out.println("请输入回复的血量X");
            y = sc.nextInt();
            if (y >= 0){
                break;
            }
            else{
                System.out.println("输入的回复不能小于0");
            }
        }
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
