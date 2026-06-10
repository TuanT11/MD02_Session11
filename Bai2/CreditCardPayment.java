package Bai2;

public class CreditCardPayment extends Payment implements Refundable{
    public CreditCardPayment(int amount){
        super(amount);
    }
    @Override
    public void pay(){
        System.out.println("Đã thanh toán bằng Credit Card");
    }
    @Override
    public void refund(){
        System.out.println("Đã hoàn trả. ");
    }
}
