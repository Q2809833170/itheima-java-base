package com.itheima.test;

//比较两个长方形面积的大小
public class Test3 {
    public static void main(String[] args) {
        double area1 = getArea(5.3, 1.7);
        double area2 = getArea(2.4, 2.7);
        compareArea(area1, area2);
    }
    //定义一个长方形
    public static double getArea(double length, double width) {
        double area =length*width;
        return area;
    }
    //比较两个长方形面积的大小
    public static void compareArea(double area1, double area2) {
        if (area1>area2) {
            System.out.println("长方形1的面积大");
        }else if (area1<area2) {
            System.out.println("长方形2的面积大");
        }else {
            System.out.println("两个长方形的面积相等");
        }
    }
}
