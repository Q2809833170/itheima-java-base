package com.itheima.test;

public class Test17 {
    public static void main(String[] args) {
        //需求:珠峰:8844430mm
        //一张纸厚度0.1mm
        //请问至少折叠多少次,达到珠峰的高度?
        int mountain = 8844430;
        double paper = 0.1;

        int count = 0;

        while(paper<=mountain){
            paper = paper*2;
            count++;
        }
        System.out.println("折叠"+count+"次,达到珠峰的高度");
    }
}
