package Bai2;

abstract class Payment{
    protected int amount;
    Payment(int amount){
        this.amount = amount;
    }
    abstract void pay();
    void printAmount(){
        System.out.printf("Số lượng là %d", this.amount);
    }
}