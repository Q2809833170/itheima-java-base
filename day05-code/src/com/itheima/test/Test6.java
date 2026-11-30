package com.itheima.test;

import java.util.Random;
import java.util.Scanner;

//猜数字
/*
    需求：猜数字游戏
    1.系统自动生成一个1~100之间的随机数
    2.键盘录入一个数字，与随机数进行比较，如果大了，提示大了，如果小了，提示小了，如果相等，提示恭喜
 */

public class Test6 {
    public static void main(String[] args) {
        Random r=new Random();
        int number = r.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        //第几次猜中的
        int count = 0;

        while (true) {
            System.out.println("请输入你的猜测数字：");
            int guess = sc.nextInt();
            count++;

            if (guess > number) {
                System.out.println("你猜的数字太大了");
            } else if (guess < number) {
                System.out.println("你猜的数字太小了");
            } else {
                System.out.println("恭喜你，猜对了");
                System.out.println("你猜了" + count + "次");
                break;
            }
        }
    }
}
