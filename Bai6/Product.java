package Bai6;

import Bai6.Untils.InputValidate;

import java.util.Scanner;

public class Product implements SolveData{
    private String productID;
    private String productName;
    private double price;
    private Status status;
    private int use = 0;
    public static Product[] listProduct = new Product[1001];
    public static int indexProduct = 0;

    public Product(String productID, String productName, double price, Status status){
        this.productID = productID;
        this.productName = productName;
        this.price = price;
        this.status = status;
    }
    public Product(){}
    public String getProductName(){
        return this.productName;
    }
    public String getProductID(){
        return this.productID;
    }
    public String getStatus(){
        return this.status.toString();
    }
    public double getPrice(){
        return this.price;
    }

    public void setProductID(String id){
        this.productID = id.isEmpty() ? this.productID : id;
    }
    public void setProductName(String name){
        this.productName = name.isEmpty() ? this.productName : name;
    }

    public void setPrice(double price){
        this.price = price == 0 ? this.price : price;
    }

    public void setStatus(String status){
        this.status = status.isEmpty() ? this.status : Status.valueOf(status);
    }

    public int getUse(){ return this.use;}
    public void upUse(){this.use = 1; }
    @Override
    public void inputData(Scanner sc){
        this.productID = InputValidate.inputProductId(sc);
        this.productName = InputValidate.inputProductName(sc);
        this.price = InputValidate.inputPriceProduct(sc);
        this.status = InputValidate.inputStatus(sc);
        listProduct[indexProduct++] = this;
    }
    @Override
    public void displayData(){
        System.out.printf("Mã sản phẩm là: %s", this.productID);
        System.out.printf("Tên sản phẩm là: %s", this.productName);
        System.out.printf("Giá sản phẩm là: %.1f", this.price);
        System.out.print("Trạng thái sản phẩm: ");
//        AVAILABLE, OUT_OF_STOCK, STOP_SELLING
        if(this.status.toString().equals(" AVAILABLE")){
            System.out.println("Có sẵn. ");
        }
        else if(this.status.toString().equals("OUT_OF_STOCK")){
            System.out.println("Trong kho đã hết. ");
        }
        else{
            System.out.println("Đã dừng bán. ");
        }
    }
}
