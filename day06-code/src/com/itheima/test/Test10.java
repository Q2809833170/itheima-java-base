package com.itheima.test;

public class Test10 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("调用change方法前："+arr[0]);
        change(arr);
        System.out.println("调用change方法后："+arr[0]);
    }
    public static void change(int[] arr){
        arr[0] = 100;
        System.out.println("调用change方法中："+arr[0]);
    }
    //方法传递参数的结论
    //1.基本数据类型，传递的是真实的数据
    //2.引用数据类型，传递的是地址值（在数组中，地址值指向的是堆内存中的数组）
}
