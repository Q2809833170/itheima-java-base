package com.itheima.loopdemo;

public class WhileDemo1 {
    public static void main(String[] args) {
        /*
        while循环格式:
        初始化语句;
        while(条件判断语句){
            循环体;
            条件控制语句;
        }
         */
        //1.利用while打印1~100;
        int i = 1;
        while (i <= 100) {
            System.out.println(i);
            i++;
        }
    }
}
