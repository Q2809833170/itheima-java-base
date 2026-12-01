package com.itheima.test;

//变化数据
//需求：
//定义一个数组，存储1,2,3,4,5,6,7,8,9,10
//遍历数组得到每一个元素。
//要求：
//1，如果是奇数，则将当前数字扩大两倍
//2，如果是偶数，则将当前数字变成二分之一
public class ArrTest3 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("变化前的数据：");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                arr[i] = arr[i] * 2;
            } else {
                arr[i] = arr[i] / 2;
            }
        }
        System.out.println("变化后数据：");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
