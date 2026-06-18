package Bai6;

import java.time.LocalDate;
import java.time.Month;
import java.util.*;

public class InvoiceManager{
    private static Scanner sc = new Scanner(System.in);
    public static ArrayList<Product> listProducts = new ArrayList<>();
    public static ArrayList<Invoice> listInvoices = new ArrayList<>();
    public static void main(String[] args){
        while(true){
            System.out.println("============ QUẢN LÝ HÓA ĐƠN ============");
            System.out.println("1. Quản lý sản phẩm. ");
            System.out.println("2. Quản lý hóa đơn. ");
            System.out.println("3. Báo cáo doanh thu. ");
            System.out.println("4. Thoát. ");
            System.out.println("==========================================");
            System.out.print("Lựa chọn của bạn: ");
            String option = sc.nextLine();
            switch(option){
                case "1":
                    showProductManager();
                    break;
                case "2":
                    showInvoiceManager();
                    break;
                case "3":
                    showReportRevenue();
                    break;
                case "4":
                    System.out.println("Goob Bye. ");
                    System.exit(0);
                    break;
            }
        }
    }
    public static void showProductManager(){
        while (true) {
            System.out.println("\n================ QUẢN LÝ SẢN PHẨM ================");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xóa sản phẩm (nếu chưa có trong hóa đơn nào)");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Thoát");
            System.out.println("==================================================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = 0;
            boolean br = true;

            try {
                choice = Integer.parseInt(sc.nextLine()); // Dùng nextLine để tránh lỗi trôi lệnh
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("--- Đang thực hiện: Thêm sản phẩm ---");
                    Product p = new Product();
                    p.inputData(sc);
                    listProducts.add(p);
                    break;
                case 2:
                    System.out.println("--- Đang thực hiện: Hiển thị danh sách ---");
                    for(var x : listProducts){
                        x.displayData();
                    }
                    break;
                case 3:
                    System.out.println("--- Đang thực hiện: Cập nhật thông tin ---");
                    while(true){
                        System.out.print("Nhập mã sản phẩm: ");
                        String Id = sc.nextLine();
                        if(Id.matches("C\\d{3}") || Id.matches("S\\d{3}") || Id.matches("A\\d{3}")){
                            boolean ok = true;
                            for(int i = 0; i < Product.indexProduct; i++){
                                if(Id.equals(Product.listProduct[i].getProductID())){
                                    String pID, name,status;
                                    double price;
                                    ok = false;
                                    while(true){
                                        System.out.print("Nhập mã mới hoặc enter để bỏ trống: ");
                                        pID = sc.nextLine();
                                        if(pID.isEmpty()) break;
                                        boolean chk = true;
                                        if(pID.matches("C\\d{3}") || pID.matches("S\\d{3}") || pID.matches("A\\d{3}")){
                                            for(int j = 0; j < Product.indexProduct; j++){
                                                if(j != i){
                                                    if(pID.equals(Product.listProduct[j])){
                                                        System.err.println("Mã mới nhập đã tồn tại trong hệ thống. ");
                                                        chk = false;
                                                        break;
                                                    }
                                                }
                                            }
                                            if(chk) break;
                                        }
                                        else{
                                            System.err.println("Mã nhập không hợp lệ. ");
                                        }
                                    }
                                    while(true){
                                        System.out.println("Nhập tên mới hoặc enter để bỏ trống: ");
                                        name = sc.nextLine();
                                        boolean chk = true;
                                        if(name.isEmpty()) break;
                                        if(name.matches("\\w{10,50}")){
                                            for(int j = 0; j < Product.indexProduct; j++){
                                                if(j != i){
                                                    if(name.equals(Product.listProduct[j])){
                                                        System.err.println("Tên mới nhập đã tồn tại trong hệ thống. ");
                                                        chk = false;
                                                        break;
                                                    }
                                                }
                                            }
                                            if(chk) break;
                                        }
                                        else{
                                            System.err.println("Tên không hợp lệ. ");
                                        }
                                    }
                                    while(true){
                                        System.out.print("Nhập giá mới hoặc bỏ qua: ");
                                        String line = sc.nextLine();
                                        if(line.isEmpty()){
                                            price = 0d;
                                            break;
                                        }
                                        try{
                                            price = Double.parseDouble(line);
                                            break;
                                        }catch(NumberFormatException e){
                                            System.err.println("Nhập giá không hợp lệ. ");
                                        }
                                    }
                                    while(true){
                                        System.out.print("Nhập trạng thái hoặc enter để bỏ qua: ");
                                        status = sc.nextLine();
                                        if(status.isEmpty()) break;
                                        if(status.equals(Status.AVAILABLE.toString()) || status.equals(Status.OUT_OF_STOCK.toString()) || status.equals(Status.STOP_SELLING.toString())) break;
                                        System.err.println("Nhập không đúng định dạng. ");
                                    }

                                    Product.listProduct[i].setProductID(pID);
                                    Product.listProduct[i].setProductName(name);
                                    Product.listProduct[i].setPrice(price);
                                    Product.listProduct[i].setStatus(status);
                                    break;
                                }
                            }
                            if(ok) System.err.println("Mã không tồn tại trong hệ thống. ");
                            else break;
                        }
                        else{
                            System.err.println("Mã nhập không hợp lệ. ");
                        }
                    }
                    break;
                case 4:
                    System.out.println("--- Sản phẩm chưa có trong hóa đơn ---");
                    for(var x : listProducts){
                        if(x.getUse() == 0){
                            x.displayData();
                        }
                    }
                    while(true){
                        System.out.print("Nhâp mã sản phẩm: ");
                        String productID = sc.nextLine();
                        if(productID.matches("C\\d{3}") || productID.matches("S\\d{3}") || productID.matches("A\\d{3}")){
                            boolean ok = true;
                            Iterator<Product> it = listProducts.iterator();
                            while(it.hasNext()){
                                Product d = it.next();
                                if(productID.equals(d.getProductID())){
                                    ok = false;
                                    it.remove();
                                    break;
                                }
                            }
                            if(ok){
                                System.err.println("Mã sản phẩm không tồn tại trong hệ thống. ");
                            }
                            else break;
                        }
                        else{
                            System.err.println("Mã nhập không hợp lệ. ");
                        }
                    }
                    break;
                case 5:
                    System.out.println("--- Đang thực hiện: Tìm kiếm sản phẩm ---");
                    while(true){
                        System.out.print("Nhập tên sản phẩm: ");
                        String line = sc.nextLine();
                        if(line.matches("\\w{10,50}")){
                            boolean ok = true;
                            for(var x : listProducts){
                                if(x.getProductName().equals(line)){
                                    x.displayData();
                                    ok = false;
                                }
                            }
                            if(ok) break;
                        }
                    }
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình.");
                    br = false;
                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1-6!");
            }
            if(br) break;
        }
    }
    public static void showInvoiceManager(){
        while(true){
            System.out.println("=============== QUẢN LÝ HÓA ĐƠN ============");
            System.out.println("1. Thêm hóa đơn.");
            System.out.println("2. Hiển thị danh sách hóa đơn. ");
            System.out.println("3. Cập nhật thông tin hóa đơn. ");
            System.out.println("4. Xóa hóa đơn. ");
            System.out.println("5. Tìm hóa đơn theo mã. ");
            System.out.println("6. Tìm khóa đơn theo tên khách hàng. ");
            System.out.println("7. Thoát. ");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");
            String line = sc.nextLine();
            boolean endProgram = true;
            switch(line){
                case "1":
                    Invoice invoice = new Invoice();
                    invoice.inputData(sc);
                    listInvoices.add(invoice);
                    break;
                case "2":
                    for(var x : listInvoices){
                        x.displayData();
                        System.out.println("----------------------");
                    }
                    break;
                case "3":
                    while(true){
                        System.out.print("Nhập mã hóa đơn: ");
                        String invoiceID = sc.nextLine();
                        if(invoiceID.matches("HD\\d{4}")){
                            boolean ok = true;
                            for(int i =0; i < Invoice.indexInvoice; i++){
                                if(invoiceID.equals(Invoice.invoiceIDs[i])){
                                    ok = false;
                                    String invoiceID_new, customerName_new, invoiceDate_new;
                                    Invoice in = null;
                                    for(var x : listInvoices){
                                        if(x.getInvoiceID().equals(invoiceID)){
                                            in = x;
                                            break;
                                        }
                                    }
                                    while(true){
                                        System.out.print("Nhập mã mới hoặc enter để bỏ qua: ");
                                        invoiceID_new = sc.nextLine();
                                        if(invoiceID_new.isEmpty()) break;
                                        boolean checkInvoiceIDNew = true;
                                        if(invoiceID_new.matches("HD\\d{4}")){
                                            for(int j = 0; j < Invoice.indexInvoice; j++){
                                                if(j != i){
                                                    if(invoiceID_new.equals(Invoice.invoiceIDs[j])){
                                                        System.err.println("Hệ thống đã tồn tại mã hóa đơn mới.");
                                                        checkInvoiceIDNew = false;
                                                        break;
                                                    }
                                                }
                                            }
                                            if(checkInvoiceIDNew) break;
                                        }
                                    }
                                    System.out.print("Nhập tên khách hàng: ");
                                    customerName_new = sc.nextLine();
                                    while(true){
                                        System.out.println("Nhập lại ngày tạo đơn hoặc bỏ trống: ");
                                        invoiceDate_new = sc.nextLine();
                                        if(invoiceDate_new.isEmpty()) break;
                                        if(invoiceDate_new.matches("\\d{4}-\\d{2}--\\d{4}")){
                                            int year = Integer.parseInt(invoiceDate_new.substring(0, 4));
                                            int month = Integer.parseInt(invoiceDate_new.substring(5, 7));
                                            int day = Integer.parseInt(invoiceDate_new.substring(8, 10));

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
                                                break;
                                            }
                                            System.err.println("Số ngày không hợp lệ. ");
                                        }
                                        else{
                                            System.err.println("Định dạng ngày không hợp lệ. ");
                                        }
                                    }
                                    while(true){
                                        System.out.println("---------------------------");
                                        System.out.println("1. Thêm chi tiết hóa đơn. ");
                                        System.out.println("2. Xóa chi thiết hóa đơn. ");
                                        System.out.println("3. Thoát. ");
                                        System.out.print("Lựa chọn của bạn: ");
                                        String option = sc.nextLine();
                                        boolean exit = true;
                                        switch(option){
                                            case "1":
                                                InvoiceDetail id = new InvoiceDetail();
                                                id.inputData(sc);
                                                in.addInvoiceDetail(id);
                                                break;
                                            case "2":
                                                while(true){
                                                    System.out.print("Nhập mã sản phẩm hóa đơn: ");
                                                    String invoiceDetailID = sc.nextLine();
                                                    if(invoiceDetailID.matches("C\\d{3}") || invoiceDetailID.matches("S\\d{3}") || invoiceDetailID.matches("A\\d{3}")){
                                                        Iterator<InvoiceDetail> it = in.getInvoiceDetail().iterator();
                                                        boolean checkRemoveInvoiceDetail = true;
                                                        while(it.hasNext()){
                                                            InvoiceDetail tmp= it.next();
                                                            if(tmp.getProduct().getProductID().equals(invoiceDetailID)){
                                                                it.remove();
                                                                checkRemoveInvoiceDetail = false;
                                                            }
                                                        }
                                                        if(checkRemoveInvoiceDetail) System.err.println("Không tồn tại mã sản phẩm. ");
                                                        else break;
                                                    }
                                                }
                                                break;
                                            case "3":
                                                exit = false;
                                                break;
                                            default:
                                                System.err.println("Không hợp lệ. ");
                                        }
                                        if(!exit) break;
                                    }
                                }
                            }
                            if(!ok) break;
                        }
                    }
                    break;

                case "4":
                    while(true){
                        System.out.print("Nhập mã hóa đơn: ");
                        String invoiceID = sc.nextLine();
                        boolean checkInvoiceID = true;
                        Iterator<Invoice> it = listInvoices.iterator();
                        while(it.hasNext()){
                            Invoice tmp = it.next();
                            if(tmp.getInvoiceID().equals(invoiceID)){
                                it.remove();
                                checkInvoiceID = false;
                            }
                        }
                        if(checkInvoiceID) break;
                        else{
                            System.err.println("Không tồn tại mã. ");
                        }
                        System.out.print("Lệnh continue để tiếp tục hay exit để rời đi: ");
                        String st = sc.nextLine();
                        if(st.equals("exit")) break;
                    }
                    break;
                case "5":
                    while(true){
                        System.out.print("Nhập mã hóa đơn: ");
                        String invoiceID = sc.nextLine();
                        if(invoiceID.matches("HD\\d{4}")){
                            boolean checkInvoiceID = true;
                            for(var x : listInvoices){
                                if(x.getInvoiceID().equals(invoiceID)){
                                    x.displayData();
                                    checkInvoiceID = false;
                                }
                            }
                            if(checkInvoiceID) break;
                            System.err.println("Mã không tồn tại trong hệ thống. ");
                        }
                        else{
                            System.err.println("Mã không đúng định dạng. ");
                        }
                    }
                    break;
                case "6":
                    while(true){
                        System.out.print("Nhập tên khách hàng: ");
                        String name = sc.nextLine();
                        if(!name.isEmpty()){
                            boolean checkName = true;
                            for(var x : listInvoices){
                                if(x.getCustomerName().equals(name)){
                                    x.displayData();
                                    checkName = false;
                                }
                            }
                            if(!checkName) break;
                            System.err.printf("Không tồn tại hóa đơn có tên %s\n", name);
                        }
                        else System.err.println("Tên không đúng định dạng. ");
                    }
                    break;
                case "7":
                    endProgram = false;
                    break;
                default:
                    System.out.println("Định dạng không hợp lệ. ");
            }
            if(!endProgram) break;
        }
    }
    public static void showReportRevenue(){
        while(true){
            System.out.println("=============QUẢN LÝ DOANH THU ==============");
            System.out.println("1. Tính tổng doanh thu tất cả hóa đơn.");
            System.out.println("2. Tìm hóa đơn có giá trị lớn nhất. ");
            System.out.println("3. Thống kê số hóa đon theo khoảng ngày. ");
            System.out.println("4. Thống kê ổng doanh thu theo tháng. ");
            System.out.println("5. Thoát. ");
            System.out.println("==============================================");
            System.out.print("Lựa chọn của bạn: ");
            boolean checkExit = true;
            String line = sc.nextLine();
            switch(line){
                case "1":
                    for(var x : listInvoices){
                        System.out.printf("Tổng doanh thu của đơn hàng có mã %s là %.2f\n", x.getInvoiceID(), x.getTotalAmount());
                    }
                    break;
                case "2":
                    double maxn = Double.MAX_VALUE;
                    Map<Double, ArrayList<Invoice>> map = new HashMap<>();
                    for(var x : listInvoices){
                        maxn = Math.max(maxn,x.getTotalAmount());
                        if(!map.containsKey(x.getTotalAmount())){
                            map.put(x.getTotalAmount(), new ArrayList<>());
                            map.get(x.getTotalAmount()).add(x);
                        }
                        else{
                            map.get(x.getTotalAmount()).add(x);
                        }
                    }
                    System.out.println("Những đơn hàng có giá trị lớn nhất: ");
                    for(var x : map.get(maxn)){
                        System.out.printf("Đơn hàng có mã %s với giá trị là %.2f", x.getInvoiceID(), x.getTotalAmount());
                    }
                    break;
                case "3":
                    while(true){
                        LocalDate startDate, endDate;
                        while(true){
                            System.out.println("Nhập ngày bắt đầu: ");
                            String stDate = sc.nextLine();
                            if(stDate.matches("\\d{4}-\\d{2}--\\d{4}")){
                                int year = Integer.parseInt(stDate.substring(0, 4));
                                int month = Integer.parseInt(stDate.substring(5, 7));
                                int day = Integer.parseInt(stDate.substring(8, 10));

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
                                    startDate = LocalDate.parse(stDate);
                                    break;
                                }
                                System.err.println("Số ngày không hợp lệ. ");
                            }
                            else{
                                System.err.println("Định dạng ngày không hợp lệ. ");
                            }
                        }
                        while(true){
                            System.out.println("Nhập ngày tạo đơn: ");
                            String eDate = sc.nextLine();
                            if(eDate.matches("\\d{4}-\\d{2}--\\d{4}")){
                                int year = Integer.parseInt(eDate.substring(0, 4));
                                int month = Integer.parseInt(eDate.substring(5, 7));
                                int day = Integer.parseInt(eDate.substring(8, 10));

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
                                    endDate = LocalDate.parse(eDate);
                                    if(startDate.compareTo(endDate) <= 0){
                                        break;
                                    }
                                }
                                System.err.println("Số ngày không hợp lệ. ");
                            }
                            else{
                                System.err.println("Định dạng ngày không hợp lệ. ");
                            }
                        }
                        for(var x : listInvoices){
                            if(startDate.compareTo(x.getInvoiceDate()) <= 0 && endDate.compareTo(x.getInvoiceDate()) >= 0){
                                x.displayData();
                            }
                        }
                        System.out.print("Lệnh continue để tiếp tục hay exit để thoát: ");
                        String chkExit = sc.nextLine();
                        if(chkExit.equals("exit")) break;
                    }
                    break;
                case "4":
                    Map<Month, ArrayList<Invoice>> listFollowMonth = new HashMap<>();
                    for(var x : listInvoices){
                        if(!listFollowMonth.containsKey(x.getInvoiceDate().getMonth())){
                            listFollowMonth.put(x.getInvoiceDate().getMonth(), new ArrayList<>());
                            listFollowMonth.get(x.getInvoiceDate().getMonth()).add(x);
                        }
                        else{
                            listFollowMonth.get(x.getInvoiceDate().getMonth()).add(x);
                        }
                    }
                    Iterator<Map.Entry<Month, ArrayList<Invoice>>> it = listFollowMonth.entrySet().iterator();
                    while(it.hasNext()){
                        Map.Entry<Month, ArrayList<Invoice>> pair = it.next();
                        System.out.printf("Hóa đơn trong tháng %s: \n", pair.getKey().toString());
                        for(var x : pair.getValue()){
                            x.displayData();
                        }
                    }
                    break;
                case "5":
                    checkExit = false;
                    System.out.println("Bye Bye! ");
                    break;
                default:
                    System.out.println("Lệnh không hợp lệ. ");
            }
            if(!checkExit) break;
        }
    }
}

