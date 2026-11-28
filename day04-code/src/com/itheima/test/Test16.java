package com.itheima.test;

import java.util.Scanner;

public class Test16 {
    public static void main(String[] args) {
        //需求:键盘录入两个数字，表示一个范围。
        //统计这个范围中。
        //既能被3整除，又能被5整除数字有多少个？

        //1.键盘录入,两个数字表示范围
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字:");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数字:");
        int num2 = sc.nextInt();

        //2.统计符合数字的个数
        int count = 0;

        System.out.println("既能被3整除，又能被5整除数字有:");
        for (int i = num1; i <= num2; i++) {
            if (i % 3 == 0 & i % 5 == 0) {
                count++;
                System.out.println(i);
            }
        }
        System.out.println("既能被3整除，又能被5整除数字共有" + count + "个");
    }
}
