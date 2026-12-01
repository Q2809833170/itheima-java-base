package com.itheima.test;
//求最值
//定义数组：33,5,22,44,55
//求最大值
//分析:1.定义一个数组
//2.定义一个变量，用来存储最大值
//3.遍历循环数组,比较大小,如果比最大值还大,则替换
//4.打印最大值

public class ArrTest4 {
    public static void main(String[] args) {
        //定义一个数组
        int[] arr={32,5,22,44,55};
        //定义一个变量，用来存储最大值
        int max =arr[0];
        //遍历数组，比较大小
        for (int i = 1; i < arr.length; i++) {
            if(max<arr[i]){
                max=arr[i];
            }
        }
        //打印最大值
        System.out.println(max);
    }
}
