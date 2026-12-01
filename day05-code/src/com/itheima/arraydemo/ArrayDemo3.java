package com.itheima.arraydemo;

public class ArrayDemo3 {
    public static void main(String[] args) {
        //循环遍历数组通用格式,idea:专用快捷:arr.fori
        //数组长度获取:arr.length

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("数组的长度:"+arr.length);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
