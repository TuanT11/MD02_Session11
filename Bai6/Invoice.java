package Bai6;

import Bai6.Untils.InputValidate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Invoice implements SolveData{
    private String invoiceID;
    private String customerName;
    private LocalDate invoiceDate;
    private ArrayList<InvoiceDetail> invoiceDetail = new ArrayList<>();
    private double totalAmount;
    public static String[] invoiceIDs = new String[1001];
    public static int indexInvoice = 0;
    public Invoice(){}

    public String getInvoiceID(){
        return this.invoiceID;
    }

    public void addInvoiceDetail(InvoiceDetail id){
        this.invoiceDetail.add(id);
    }

    public String getCustomerName(){return this.customerName;}

    public ArrayList<InvoiceDetail> getInvoiceDetail(){
        return this.invoiceDetail;
    }

    public double getTotalAmount(){
        return this.totalAmount;
    }
    public LocalDate getInvoiceDate(){
        return this.invoiceDate;
    }
    @Override
    public void inputData(Scanner sc){
        this.invoiceID = InputValidate.inputInvoiceID(sc);
        invoiceIDs[indexInvoice++] = this.invoiceID;
        this.customerName = InputValidate.inputCustomerName(sc);
        this.invoiceDate = InputValidate.inputInvoiceDate(sc);
        for(var x : InvoiceManager.listProducts){
            if(x.getStatus().equals(Status.AVAILABLE.toString())){
                x.displayData();
            }
        }
        while(true){
            InvoiceDetail id = new InvoiceDetail();
            id.inputData(sc);
            this.invoiceDetail.add(id);
            System.out.print("Lệnh continue để tiếp tục thêm sản phẩm hoặc exit để thoát: ");
            String st = sc.nextLine();
            if(st.equals("exit")) break;
        }
        double sum = 0d;
        for(var x : this.invoiceDetail){
            sum += x.getSubTotal();
        }
        this.totalAmount = sum;
    }
    @Override
    public void displayData(){
        System.out.printf("Mã hóa đơn: %s\n", this.invoiceID);
        System.out.printf("Tên khách hàng: %s\n", this.customerName);
        System.out.printf("Ngày tạo đơn: %s\n", this.invoiceDate.toString());
        System.out.println("Chi tiết hóa đơn: ");
        for(var x : this.invoiceDetail){
            x.displayData();
        }
        System.out.printf("Tổng tiền hóa đơn: %.1f\n", this.totalAmount);
    }
}
