package com.itheima.test;

import java.util.Random;

public class Test5 {
    public static void main(String[] args) {
        //1.生成随机数的范围:1~100
        Random r =new Random();
//        int number =r.nextInt(100)+1;
//        System.out.println("随机数是:"+number);

        //2.生成随机数的范围5~19
        int number2 = r.nextInt(15)+5;
        System.out.println("随机数是:"+number2);
    }
}
