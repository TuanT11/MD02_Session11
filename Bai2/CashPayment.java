package Bai2;

public class CashPayment extends Payment{
    public CashPayment(int amount){
        super(amount);
    }
    @Override
    public void pay(){
        System.out.println("Đã thanh toán bằng Cash.");
    }
}
