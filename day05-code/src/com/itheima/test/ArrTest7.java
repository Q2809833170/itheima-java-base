package com.itheima.test;

import java.util.Random;

//打乱数据
//需求：定义一个数组，存入1~5。要求打乱数组中所有数据的顺序。
public class ArrTest7 {
    public static void main(String[] args) {
        //定义一个数组
        int[] arr = {1, 2, 3, 4, 5};
        Random r = new Random();

        System.out.println("打乱前：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 0; i < arr.length; i++) {
            int num = r.nextInt(arr.length);
            int temp =arr[num];
            arr[num]=arr[i];
            arr[i]=temp;
        }

        System.out.println();
        System.out.println("打乱后：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
