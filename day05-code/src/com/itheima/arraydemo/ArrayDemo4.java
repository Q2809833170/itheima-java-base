package com.itheima.arraydemo;

public class ArrayDemo4 {
    public static void main(String[] args) {
        /*定义一个数组,用来存储班级中50个学生姓名,
        姓名未知,
         */
        //格式:
        //数据类型[] 数组名 = new 数据类型[数组长度];
        String[] names = new String[50];
        names[0] = "张三";
        names[1] = "李四";
        names[2] = "王五";

        System.out.println(names[0]);
        System.out.println(names[1]);
        System.out.println(names[2]);
        //数组默认初始化值的规律
        //整数类型,默认初始化值为0
        //浮点数类型,默认初始化值为0.0
        //布尔类型,默认初始化值为false
        //字符类型,默认初始化值为空格'\u0000'
        //引用类型,默认初始化值为null
        int[] arr = new int[10];
        System.out.println(arr[0]);
    }
}

