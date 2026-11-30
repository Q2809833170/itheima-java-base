package com.itheima.test;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
        //先获取一个随机数
        //0~9
        Random r = new Random();
        int number = r.nextInt(10);
        System.out.println("随机数是:" + number);
    }
}
