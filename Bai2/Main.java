package Bai2;
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Payment[] list = new Payment[3];
        list[1] = new CashPayment(100);
        list[0] = new CreditCardPayment(120);
        list[2] = new EWalletPayment(300);

        for(var x : list){
            x.pay();
            if(x instanceof Refundable){
                Refundable r = (Refundable) x;
                r.refund();
            }
        }
    }
}
