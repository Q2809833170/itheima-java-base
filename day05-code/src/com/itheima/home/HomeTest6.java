package com.itheima.home;

import java.util.Scanner;

public class HomeTest6 {
    public static void main(String[] args) {
        int[] arr = {12, 14, 23, 45, 66, 68, 70, 77, 90, 91};
        int[] new_arr = new int[arr.length];
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字:");
        int num = sc.nextInt();

        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>num){
                index = i;
                break;// 找到第一个大于num的元素，插入到该位置
            }
        }

        for (int i = 0; i < new_arr.length; i++) {
            if(i<index){
                new_arr[i] = arr[i];
            }else if(i==index){
                new_arr[i] = num;
            }else{
                new_arr[i] = arr[i-1];
            }
        }
        System.out.println("插入后的数组为:");
        for (int i = 0; i < new_arr.length; i++) {
            System.out.print(new_arr[i] + " ");
        }
    }
}
