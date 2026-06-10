package Bai2;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(int amount){
        super(amount);
    }
    @Override
    public void pay(){
        System.out.println("Đã thanh toán bằng EWallet. ");
    }
    @Override
    public void refund(){
        System.out.println("Đã hoàn trả. ");
    }
}
