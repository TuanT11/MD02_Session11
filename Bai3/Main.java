package Bai3;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Employee[] list = new Employee[2];
        list[0] = new FullTimeEmployee("Nguyen Van A", 100, 1000000);
        list[1] = new PartTimeEmployee("Nguyen Van B", 200, 12, 130);
        for(var x : list){
            x.showInfor();
            x.calculateSalary();
            if(x instanceof BonusEligible){
                BonusEligible b = (BonusEligible) x;
                System.out.printf("Tiền thưởng là %.2f\n", b.calculateBonus());
            }
            else{
                System.out.println("Không có Bonus");
            }
        }
    }
}
