package com.itheima.ifdemo;

//需求：键盘录入女婿的酒量，如果大于2斤，老丈人给出回应，否则没有任何回应
//if语句的格式:
//if(关系表达式){
//     语句体;
// }

import java.util.Scanner;

public class IfDemo1 {
    public static void main(String[] args) {
        //1.键盘录入女婿的酒量
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入女婿的酒量:");
        int wine = sc.nextInt();
        //2.对酒量进行判断
        if(wine>2){
            System.out.println("小伙子,不错呦!");
        }
    }
}
