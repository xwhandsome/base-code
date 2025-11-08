package cn.edu.njupt.variable;

public class VariableDemo2 {
    public static void main(String[] args) {
        /*
            我方：皮卡丘         对方：妙蛙种子
            我方攻击力：220      对方攻击力：210
            我方防御力：85       对方防御力：80
            我方血量：1012.5     对方血量：1223.3
            十万伏特加成：1.2     飞叶快刀加成：1.3

            技能造成伤害的公式：攻击力 * 技能加成 - 对方防御力
            普攻造成伤害的公式：攻击力 - 对方防御力

            计算：
                我方第一次普工造成多少伤害？对方剩余血量？
                我方第二次技能攻击造成多少伤害？对方剩余血量？
         */
        //皮卡丘属性
        double PikachuAttack = 220;
        double PikachuDefense = 85;
        double PikachuHP = 1012.5;
        double PikachuThunderbolt = 1.2;

        //妙蛙种子属性
        double BulbasaurAttack = 210;
        double BulbasaurDefense = 80;
        double BulbasaurHP = 1223.3;
        double BulbasaurLeafBlade = 1.3;

        double damage = PikachuAttack - BulbasaurDefense;
        BulbasaurHP = BulbasaurHP - damage;
        System.out.println("我方第一次普攻造成" + damage + "伤害，对方剩余" + BulbasaurHP + "血");
        damage = PikachuAttack * PikachuThunderbolt - BulbasaurDefense;
        BulbasaurHP = BulbasaurHP - damage;
        System.out.println("我方第二次十万伏特造成" + damage + "伤害，对方剩余" + BulbasaurHP + "血");
    }
}
