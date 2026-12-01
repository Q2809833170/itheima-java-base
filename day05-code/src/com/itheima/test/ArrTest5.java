package com.itheima.test;

import java.util.Random;

//练习5：统计个数
//需求：生成10个1~100之间的随机数存入数组。
//1）求出所有数据的和
//2）求所有数据的平均数
//3）统计有多少个数据比平均值小
public class ArrTest5 {
    public static void main(String[] args) {
        Random r=new Random();
        int[] arr=new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=r.nextInt(100)+1;
        }
        //1.求出所有数据的和
        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
        }
        //2.求出所有数据的平均数
        int average =sum/arr.length;
        //3.统计有多少个数据比平均值小
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(average>arr[i]){
                count++;
            }
        }
        System.out.println("和为:"+sum);
        System.out.println("平均值为:"+average);
        System.out.println("比平均值小的个数为:"+count);
    }
}
