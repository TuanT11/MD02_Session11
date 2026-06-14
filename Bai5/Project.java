package Bai5;

import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Project implements SolveData{
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Status status;
    private ArrayList<Employee> employees = new ArrayList<>();
    public static String[] listID = new String[1001];
    public static String[] listName = new String[1001];
    public static int indexID = 0;
    public static int indexName = 0;

    public Project(){}
    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Status status){
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public String getProjectId(){
        return this.projectId;
    }

    public String getProjectName(){
        return this.projectName;
    }

    public LocalDate getStartDate(){
        return this.startDate;
    }

    public LocalDate getEndDate(){
        return this.endDate;
    }

    public Status getStatus(){
        return this.status;
    }
    public void setProjectId(String projectId){
        this.projectId = projectId;
    }

    public void setProjectName(String projectName){
        this.projectName = projectName;
    }

    public void setStartDate(LocalDate startDate){
        this.startDate = startDate;
    }

    public void addEmployeeIntoProject(Employee e){
        this.employees.add(e);
    }

    public void setEndDate(LocalDate endDate){ this.endDate = endDate; }
    public void setStatus(Status status){ this.status = status; }
    public ArrayList<Employee> getList(){
        return this.employees;
    }
    @Override
    public void inputData(Scanner sc){
        while(true){
            System.out.print("Nhập mã dự án: ");
            String line = sc.nextLine();
            Pattern p = Pattern.compile("P\\d{4}");
            Matcher m = p.matcher(line);
            boolean ok = true;
            if(m.matches()){
                for(var x : listID){
                    if(x.equals(line)){
                        System.err.println("Mã dự án đã tồn tại, vui lòng nhập lại mã mới. ");
                        ok = false;
                    }
                }
                if(ok){
                    this.projectId = line;
                    listID[indexID++] = line;
                    break;
                }
            }
            else{
                System.err.println("Mã xác thực không hợp lệ. ");
            }
        }
        while(true){
            System.out.print("Nhập tên dự án: ");
            String line = sc.nextLine();
            boolean ok = true;
            if(line.length() >= 10 && line.length() <= 50){
                for(var x : listName){
                    if(x.equals(line)){
                        System.err.println("Mã dự án đã xuất hiện, vui lòng nhập lại mã mới.");
                        ok = false;
                    }
                }
                if(ok){
                    this.projectName = line;
                    listName[indexName++] = line;
                    break;
                }
            }
            else{
                System.err.println("Tên dự an không phù hợp, phải tối thiểu 10 kí tự và tối đa 50 kí tự. ");
            }
        }
        while(true){
            System.out.print("Ngày bắt đầu dự án: ");
            String dateStr = sc.nextLine();
            boolean ok = true;
            if(dateStr.matches("\\d{4}-\\d{2}-\\d{2}")){
                int year = Integer.parseInt(dateStr.substring(0, 4));
                int month = Integer.parseInt(dateStr.substring(5, 7));
                int day = Integer.parseInt(dateStr.substring(8, 10));

                // 2. Kiểm tra tháng (1-12)
                if (month < 1 || month > 12) continue;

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
                    this.startDate = LocalDate.of(year, month, day);
                    break;
                }
            }
            else{
                System.err.println("Nhập sai định dang ngày. ");
            }
        }

        while(true){
            System.out.print("Ngày kết thúc dự án: ");
            String dateStr = sc.nextLine();
            boolean ok = true;
            if(dateStr.matches("\\d{4}-\\d{2}-\\d{2}")){
                int year = Integer.parseInt(dateStr.substring(0, 4));
                int month = Integer.parseInt(dateStr.substring(5, 7));
                int day = Integer.parseInt(dateStr.substring(8, 10));

                // 2. Kiểm tra tháng (1-12)
                if (month < 1 || month > 12) continue;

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
                    LocalDate temp = LocalDate.of(year, month, day);
                    int check = this.startDate.compareTo(temp);
                    if(check > 0){
                        System.err.println("Ngày kết thúc phải sau ngày bắt đầu. ");
                        continue;
                    }
                    this.endDate = temp;
                    break;
                }
            }
            else{
                System.err.println("Nhập sai định dang ngày. ");
            }
        }

        while(true){
            System.out.println("Nhập trạng thái dự án.");
            String line = sc.nextLine();
            if(line.equals("PLANNING") || line.equals("FINISHED") || line.equals("RUNNING")){
                this.status = Status.valueOf(line);
            }
            System.err.println("Nhập đúng trạng thái dự án. ");
        }
    }
    @Override
    public void displayData(){
        System.out.println("Mã dự án: " + this.projectId);
        System.out.println("Tên dự án: " + this.projectName);
        DateTimeFormatter format = DateTimeFormatter.ofPattern("YYYY-MM-DD");
        System.out.println("Ngày bắt đầu dự án: " + this.startDate.format(format));
        System.out.println("Ngày kết thúc dự án: " + this.endDate.format(format));
        String st = this.status.toString();
        if(st.equals(Status.PLANNING.toString())){
            System.out.println("Dự án hiện tại vẫn đang lên kế hoạch. ");
        }
        else if(st.equals(Status.RUNNING.toString())){
            System.out.println("Dự án hiện tại đang được triển khai. ");
        }
        else{
            System.out.println("Dự án đã hoàn thành.");
        }
        System.out.println("Số người hiện tại đang tham gia dự án là: " + employees.size());
    }

    public void addEmployee(Scanner sc){
        Employee e = new Employee();
        e.inputData(sc);
        this.employees.add(e);
    }

    public static int checkById(String id){
        for(int i =0; i<indexID; i++){
            if(id.equals(listID[i])){
                return i;
            }
        }
        return -1;
    }

    public static boolean checkByNewIdAndNewName(int idx, String nameOld, String idNew, String nameNew){
        for(int i = 0; i < indexID; i++){
            if(i != idx){
                if(idNew.equals(listID[i]) ){
                    return false;
                }
            }
        }
        int idxName = 0;
        for(int i = 0; i < indexName; i++){
            if(nameOld.equals(listName[i])){
                idxName = i;
            }
        }
        for(int i = 0; i < indexName; i++){
            if(i != idxName){
                if(nameNew.equals(listName[i])){
                    return false;
                }
            }
        }
        return true;
    }
}
