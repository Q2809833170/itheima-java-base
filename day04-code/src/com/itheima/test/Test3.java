package com.itheima.test;

import java.util.Scanner;
/*
if条件判断语句的第二种格式
     if(关系表达式){
        语句体2;
     }else{
        语句体2
     }
 */
public class Test3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("请输入身上的钱:");
        int money = sc.nextInt();
        if(money>=100){
            System.out.println("去网红餐厅");
        }else{
            System.out.println("吃沙县小吃");
        }
    }
}
