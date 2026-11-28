package com.itheima.test;
//红绿灯--自动驾驶
public class Test2 {
    public static void main(String[] args) {
        //1.定义三种灯的状态
        //true 亮    false 灭
        boolean isLightGreen=false;
        boolean isLightYellow=false;
        boolean isLightRed=true;

        if(isLightGreen){
            System.out.println("go!go!go!");
        }
        if (isLightYellow){
            System.out.println("slow!!!");
        }
        if (isLightRed){
            System.out.println("stop!!");
        }
    }
}
