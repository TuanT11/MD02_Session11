package Bai1;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Shape[] list = new Shape[3];
        list[0] = new Circle("Hình a", 5.6);
        list[1] = new Rectangle("Hinh B", 10, 19);
        list[2] = new Circle("Hinh C", 3.5);
        for(var x : list){
            x.displayInfor();
        }
    }
}
