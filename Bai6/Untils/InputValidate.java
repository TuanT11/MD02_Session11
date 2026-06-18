package Bai6.Untils;

import Bai6.Invoice;
import Bai6.Product;
import Bai6.Status;

import java.time.LocalDate;
import java.util.Scanner;

public class InputValidate{
    public static String inputProductId(Scanner sc){
        while(true){
            System.out.print("Nhâp mã sản phẩm: ");
            String productID = sc.nextLine();
            if(productID.matches("C\\d{3}") || productID.matches("S\\d{3}") || productID.matches("A\\d{3}")){
                boolean ok = true;
                for(int i = 0; i < Product.indexProduct; i++){
                    if(productID.equals(Product.listProduct[i].getProductID())){
                        System.err.println("Má sản phẩm này đã tồn tại trong hệ thống. ");
                        ok = false;
                        break;
                    }
                }
                if(ok) return productID;
            }
            else System.err.println("Mã nhập không hợp lệ.");
        }
    }

    public static String inputProductName(Scanner sc){
        while(true){
            System.out.print("Nhập tên sản phẩm (không chứa kí tự số): ");
            String productName = sc.nextLine();
            if(productName.matches("\\w{10,50}")){
                boolean ok = true;
                for(int i = 0; i < Product.indexProduct; i++){
                    if(productName.equals(Product.listProduct[i].getProductName())){
                        System.err.println("Tên sản phẩm này đã tồn tại. ");
                        ok = false;
                        break;
                    }
                }
                if(ok) return productName;
            }
            System.err.println("Tên nhập không hợp lệ. ");
        }
    }


    public static double inputPriceProduct(Scanner sc){
        while(true){
            System.out.println("Nhập giá sản phẩm: ");
            String price = sc.nextLine();
            try{
                double res = Double.parseDouble(price);
                if(res <= 0 ) continue;
                return res;
            }catch(NumberFormatException e){
                System.err.println("Không đúng định dạng. ");
            }
        }
    }

    public static Status inputStatus(Scanner sc){
        while(true){
            System.out.println("Nhập trạng thái (AVAILABLE, OUT_OF_STOCK, STOP_SELLING): ");
            String status = sc.nextLine();
            if(status.equals("AVAILABLE") || status.equals("OUT_OF_STOCK") || status.equals("STOP_SELLING")){
                return Status.valueOf(status);
            }
            System.err.println("Trạng sản phẩm không hợp lệ. ");
        }
    }

    public static int inputQuantity(Scanner sc){
        while(true){
            System.out.print("Nhập số lượng mua: ");
            String quantity = sc.nextLine();
            try{
                int qt = Integer.parseInt(quantity);
                return qt;
            } catch(NumberFormatException e){
                System.err.println("Định dạng số sai. ");
            }
        }
    }

    public static String inputInvoiceID(Scanner sc){
        while(true){
            System.out.print("Nhập mã hóa đơn: ");
            String invoiceID = sc.nextLine();
            if(invoiceID.matches("HD\\d{4}")){
                boolean ok = true;
                for(int i=0; i< Invoice.indexInvoice; i++){
                    if(invoiceID.equals(Invoice.invoiceIDs[i])){
                        System.err.println("Mã đã tồn tại trong hệ thống. ");
                        ok = false;
                        break;
                    }
                }
                if(ok) return invoiceID;
            }
            else{
                System.err.println("Mã hóa đơn không hợp lệ. ");
            }
        }
    }

    public static String inputCustomerName(Scanner sc){
        while(true){
            System.out.print("Nhập tên khách hàng: ");
            String customerName = sc.nextLine();
            if(customerName.length() > 0) return customerName;
            System.err.println("Tên không được để trống. ");
        }
    }

    public static LocalDate inputInvoiceDate(Scanner sc){
        while(true){
            System.out.println("Nhập ngày tạo đơn: ");
            String invoiceDate = sc.nextLine();
            if(invoiceDate.matches("\\d{4}-\\d{2}--\\d{2}")){
                int year = Integer.parseInt(invoiceDate.substring(0, 4));
                int month = Integer.parseInt(invoiceDate.substring(5, 7));
                int day = Integer.parseInt(invoiceDate.substring(8, 10));

                // 2. Kiểm tra tháng (1-12)
                if (month < 1 || month > 12){
                    System.err.println("Số tháng không hợp lệ. ");
                    continue;
                }

                // 3. Xác định số ngày tối đa của tháng
                int maxDays = 31;
                if (month == 4 || month == 6 || month == 9 || month == 11) {
                    maxDays = 30;
                } else if (month == 2) {
                    // Kiểm tra năm nhuận cho tháng 2
                    maxDays = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0) ? 29 : 28;
                }

                // 4. Kiểm tra ngày
                if(day >= 1 && day <= maxDays){
                    return LocalDate.parse(invoiceDate);
                }
                System.err.println("Số ngày không hợp lệ. ");
            }
            else{
                System.err.println("Định dạng ngày không hợp lệ. ");
            }
        }
    }
}
