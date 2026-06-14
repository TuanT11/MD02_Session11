package Bai5;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import Bai5.CheckException.CheckNumber;

public class Employee implements SolveData{
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;
    private static String[] list = new String[1001];
    private static int index = 0;

    public Employee(){}
    public Employee(String employeeId, String employeeName, Role role, double salary){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    public double getSalary(){
        return this.salary;
    }

    public String getName(){
        return this.employeeName;
    }

    public String getId(){
        return this.employeeId;
    }
    public Role getRole(){
        return this.role;
    }

    public void setEmployeeName(String employeeName){
        this.employeeName = employeeName;
    }
    public void setRole(Role role){
        this.role = role;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }

    @Override
    public void inputData(Scanner sc){
        while(true){
            System.out.print("Nhập mã sinh viên theo định dạng (E.... tối đa 5 kí tự): ");
            String line = sc.nextLine();
            Pattern p = Pattern.compile("E\\d{4}]");
            Matcher m = p.matcher(line);
            boolean ok = true;
            if(m.matches()){
                for(var x : list){
                    if(line.equals(x)){
                        System.err.println("Đã tồn tại mã nhân viên, vui lòng nhập mã nhân viên mới.");
                        ok = false;
                    }
                }
                if(ok){
                    this.employeeId = line;
                    list[index++] = line;
                    break;
                }
            }
            else{
                System.err.println("Nhập sai định dạng, vui lòng nhập lại. ");
            }
        }
        while(true){
            System.out.print("Nhập tên nhân viên: ");
            String line = sc.nextLine();
            if(line.length() >= 6 && line.length() <= 30) {
                this.employeeName = line;
                break;
            }
            System.err.println("Tên nhân sự phải từ 6 đến tối đa 30 kí tự. ");
        }
        while(true){
            System.out.print("Nhập vai tr nhân viên(DEV/TESTER/PM/BA): ");
            String line = sc.nextLine();
            if(line.equals("TESTER") || line.equals("DEV") || line.equals("PM") || line.equals("BA")){
                this.role = Role.valueOf(line);
                break;
            }
            System.err.println("Nhập sai định dang. ");
        }
        while(true){
            System.out.print("Nhập mức lương: ");
            String line = sc.nextLine();
            if(CheckNumber.checkNumber(line)){
                this.salary = Integer.parseInt(line);
                break;
            }
            System.err.println("Nhập không hợp lệ. ");
        }
    }
    @Override
    public void displayData(){
        System.out.println("Mã nhận viên: " + this.employeeId);
        System.out.println("Tên nhân viên: " + this.employeeName);
        System.out.println("Vai trò nhân viên: " + this.role);
        System.out.println("Mức lương nhân viên: " + this.salary);
    }

    public static boolean checkById(String id){
        for(int i = 0; i < index ; i++){
            if(list[i].equals(id)){
                return false;
            }
        }
        return true;
    }
}
