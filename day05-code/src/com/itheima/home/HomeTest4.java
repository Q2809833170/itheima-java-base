package com.itheima.home;

import java.util.Random;

public class HomeTest4 {
    public static void main(String[] args) {
        int[] arr = new int[9];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(10);
        }
        System.out.println("数组元素为：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int num = 0;
        for (int i = 0; i < arr.length; i++) {
            num = num * 10 + arr[arr.length - 1 - i];
        }
        System.out.println("数组元素组成的数字为：");
        System.out.println(num);
    }
}
