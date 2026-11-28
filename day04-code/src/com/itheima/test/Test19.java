package com.itheima.test;

import java.util.Scanner;

/*需求：
 给定两个整数，被除数dividend和除数divisor（都是正数，且不超过int的范围）
 将两数相除，要求不使用乘法、除法和 % 运算符。
 得到商和余数。
 */
public class Test19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入被除数:");
        int dividend = sc.nextInt();
        System.out.println("请输入除数:");
        int divisor = sc.nextInt();
        //定义商
        int quotient = 0;
        //定义余数
        int remainder = 0;

        while (dividend > divisor) {
            dividend = dividend - divisor;
            quotient++;
        }
        remainder = dividend;
        System.out.println("商为:" + quotient);
        System.out.println("余数为:" + remainder);

    }
}
