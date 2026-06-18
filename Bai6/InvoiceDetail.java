package Bai6;

import Bai6.Untils.InputValidate;

import java.util.Scanner;

public class InvoiceDetail implements SolveData{
    private Product product;
    private int quantity;
    private double subTotal;

    public InvoiceDetail(){}

    public Product getProduct(){
        return this.product;
    }
    @Override
    public void inputData(Scanner sc){
        while(true){
            System.out.print("Nhập mã sản phẩm: ");
            String productID = sc.nextLine();
            if(productID.matches("C\\d{3}") || productID.matches("S\\d{3}") || productID.matches("A\\d{3}")){
                boolean ok = true;
                for(int i = 0; i < Product.indexProduct; i++){
                    if(productID.equals(Product.listProduct[i].getProductID()) && Product.listProduct[i].getStatus().equals("AVAILABLE")){
                        this.product = Product.listProduct[i];
                        ok = false;
                        break;
                    }
                }
                if(ok){
                    System.err.println("Không tìm thấy mã sản phẩm này trong kho. ");
                }
                else{
                    break;
                }
            }
            System.err.println("Mã nhập không hợp lệ. ");
        }
        this.quantity = InputValidate.inputQuantity(sc);
        this.subTotal = this.quantity * this.product.getPrice();
    }

    public double getSubTotal(){
        return this.subTotal;
    }

    @Override
    public void displayData(){
        this.product.displayData();
        System.out.printf("Số lượng: %d", this.quantity);
        System.out.printf("Thành tiền: %.1f", this.subTotal);
    }
}
