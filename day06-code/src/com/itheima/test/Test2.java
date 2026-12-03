package com.itheima.test;

public class Test2 {
    public static void main(String[] args) {
        //需求:求圆的面积
        getArea(1.5);
    }

    public static void getArea(double radius) {
        double area = radius * radius * 3.14;

        System.out.println(area);
    }
}
