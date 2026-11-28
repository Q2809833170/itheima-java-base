package com.itheima.test;

import java.util.Scanner;

/*
需求：给你一个整数 x 。
如果 x 一个回文整数，打印 true ，否则，返回 false 。
解释：回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。
例如，121 是回文，而 123 不是。
 */
public class Test18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数:");
        int x = sc.nextInt();
        //定义一个临时变量记录原来x获取的值
        int temp = x;
        int num = 0;

        while (x!=0) {
            //获取从右到左的第一位数字
            int single = x % 10;
            //修改一下x记录的值
            x = x / 10;
            //把当前获取的数字拼到最右边
            num = num * 10 + single;
        }
        System.out.println(num);
        System.out.println(num==temp);
    }
}
