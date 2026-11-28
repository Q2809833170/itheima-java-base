package com.itheima.test;

public class Test8 {
    public static void main(String[] args) {
        //1.定义三种灯的状态
        //true 亮    false 灭
        boolean isLightGreen=true;
        boolean isLightYellow=false;
        boolean isLightRed=false;

        if(isLightGreen){
            System.out.println("go!go!go!");
        }else if (isLightYellow){
            System.out.println("slow!!!");
        }else if (isLightRed){
            System.out.println("stop!!");
        }
    }
}
