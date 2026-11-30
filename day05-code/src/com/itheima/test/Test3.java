package com.itheima.test;

import java.util.Scanner;

//求质数
//质数:如果一个数只能被1和本身整除,那么这个数就是质数,否则这个数叫做合数
public class Test3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("请输入一个正整数:");
        int number = sc.nextInt();

        //定义一个状态,表示这个数是否为质数:是质数:true;不是质数false.
        boolean flag = true;

        //判断一个数是不是质数
        //写一个循环,从2开始判断,一直判断到number-1为止,看这个范围内有没有数能被number整除

        for (int i = 2; i < number; i++) {
            if(number%i==0){
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println(number+"是质数");
        }else{
            System.out.println(number+"不是质数");
        }
    }
}
