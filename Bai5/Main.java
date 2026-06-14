package Bai5;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main{
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        EmployeeManager em = new EmployeeManager();
        ProjectManager pm = new ProjectManager();
        while(true){
            System.out.println("==============QUẢN LÝ DỰ ÁN=========");
            System.out.println("1. Quản lý nhân viên. ");
            System.out.println("2. Quản lý dự án. ");
            System.out.println("3. Thoát. ");
            System.out.println("====================================");
            System.out.println("Lựa chọn của bạn: ");
            String line = sc.nextLine();
            switch(line){
                case "1":
                    showManagerEmployee(em);
                    break;
                case "2":
                    showManagerProject(pm);
                    break;
                case "3":
                    System.out.println("Tạm biệt. ");
                    System.exit(0);
                    break;
            }
        }
    }

    public static void showManagerEmployee(EmployeeManager em){

        while(true){
            boolean ok = true;
            System.out.println("============ QUẢN LÝ NHÂN VIÊN=============");
            System.out.println("1. Thêm nhân viên. ");
            System.out.println("2. Hiển thị danh sách nhân viên. ");
            System.out.println("3. Cập nhật thông tin nhân viên. ");
            System.out.println("4. Xóa nhân viên. ");
            System.out.println("5. Tìm kiếm nhân viên theo tên. ");
            System.out.println("6. Sắp xếp nhân viên theo lương giảm dần. ");
            System.out.println("7. Thoát. ");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");
            String line = sc.nextLine();
            switch(line){
                case "1":
                    while(true){
                        Employee e = new Employee();
                        e.inputData(sc);
                        em.addEmployee(e);
                        System.out.println("Lệnh c để tiếp tục thêm hoặc exit để rời đi.");
                        String sta = sc.nextLine();
                        if(sta.equals("exit")){
                            continue;
                        }
                        break;
                    }
                    break;
                case "2":
                    System.out.println("========DANH SÁCH NHÂN VIÊN==========");
                    em.displayListEmployee();
                    break;
                case "3":
                    while(true){
                        System.out.print("Nhập mã nhân sự (E....): ");
                        String id = sc.nextLine();
                        if(id.matches("E\\d{4}")){
                            if(Employee.checkById(id)){
                                System.out.print("Nhập tên nhân viên hoặc enter để bỏ qua: ");
                                String nameEmployee = sc.nextLine();
                                String roleEmployee;
                                while(true){
                                    System.out.print("Nhập vai trò của nhân viên hoặc enter để bỏ qua: ");
                                    roleEmployee = sc.nextLine();
                                    if(!roleEmployee.isEmpty()){
                                        if(!roleEmployee.equals(Role.TESTER.toString()) &&
                                                !roleEmployee.equals(Role.DEV.toString()) &&
                                                !roleEmployee.equals(Role.PM.toString()) &&
                                                !roleEmployee.equals(Role.BA.toString())){
                                            System.err.println("Không đúng định dạng. ");
                                            continue;
                                        }
                                    }
                                    break;
                                }
                                System.out.print("Nhập lương nhân sư hoặc enter để bỏ qua: ");
                                String salaryEmployee = sc.nextLine();
                                em.updateInforEmployee(id, nameEmployee, roleEmployee, salaryEmployee);
                                break;
                            }
                            else{
                                System.err.println("Mã nhân sự không tồn tại trong hệ thống. ");
                            }
                        }
                    }
                    break;
                case "4":
                    while(true){
                        System.out.print("Nhập mã nhân sự (E....): ");
                        String id = sc.nextLine();
                        if(id.matches("E\\d{4}")){
                            if(Employee.checkById(id)){
                                em.removeEmployee(id);
                                break;
                            }
                            else{
                                System.err.println("Mã nhân sự không tồn tại trong hệ thống. ");
                            }
                        }
                    }
                    break;
                case "5":
                    while(true){
                        System.out.print("Nhập tên nhân viên: ");
                        String name = sc.nextLine();
                        em.searchNameEmployee(name);
                        System.out.print("Lệnh continue để tiếp tục tìm hoặc exit để rời đi: ");
                        String st = sc.nextLine();
                        if(st.equals("continue")) continue;
                        break;
                    }
                    break;
                case "6":
                    System.out.println("Sắp xếp nhân viên theo lương. ");
                    em.SortEmployeeWithSalary();
                    em.displayListEmployee();
                    break;
                case "7":
                    ok = false;
                    break;
                default:
                    System.out.println("Nhập sai định dạng. ");
            }
            if(!ok) break;
        }
    }

    public static void  showManagerProject(ProjectManager pm){
        while(true){
            boolean ok = true;
            System.out.println("=============QUẢN LÝ DỰ ÁN==========");
            System.out.println("1. Thêm dự án. ");
            System.out.println("2. Hiển thị danh sách dự án. ");
            System.out.println("3. Cập nhật thông tin dự án. ");
            System.out.println("4. Xóa dự án (khi chưa có nhân viên nào tham gia).");
            System.out.println("5. Thêm nhân viên vào dự án. ");
            System.out.println("6. Tìm dự án theo tên. ");
            System.out.println("7. Thống kê nhân viên theo vai trò của dự án. ");
            System.out.println("8. Tìm dự án đang chạy và gần kết thúc nhất. ");
            System.out.println("9. Thoát. ");
            System.out.println("=====================================");
            System.out.print("Lựa chọn của bạn: ");
            String option = sc.nextLine();
            switch(option){
                case "1":
                    while(true){
                        Project p = new Project();
                        p.inputData(sc);
                        pm.addProject(p);
                        System.out.println("Lệnh continue để tiếp tục hoặc exit để thoát. ");
                        String st = sc.nextLine();
                        if(st.equals("exit")) break;
                    }
                    break;
                case "2":
                    pm.displayListProject();
                    break;
                case "3":
                    while(true){
                        System.out.print("Nhập mã dự án: ");
                        String id = sc.nextLine();
                        if(id.matches("P\\d{4}")){
                            int idx = Project.checkById(id);
                            if(idx != -1){
                                while(true){
                                    String ma_new, ten_new, startDate, endDate, status;
                                    while(true){
                                        while(true){
                                            System.out.print("Nhập mã mới: ");
                                            ma_new = sc.nextLine();
                                            if(ma_new.matches("P\\d{4}") || ma_new.isEmpty()) break;
                                            System.err.println("Sai định dạng. ");
                                        }
                                        while(true){
                                            System.out.print("Nhập tên mới dự án: ");
                                            ten_new = sc.nextLine();
                                            if((ten_new.length() >= 10 || ten_new.length() <=50) || ten_new.isEmpty()) break;
                                            System.err.println("Sai định dạng. ");
                                        }
                                        if(Project.checkByNewIdAndNewName(idx, pm.getNameById(id), ma_new, ten_new)){
                                            break;
                                        }
                                        System.err.println("Đã tồn tại mã/tên này trong hệ thống. ");
                                    }
                                    while(true){
                                        System.out.print("Ngày bắt đầu dự án hoặc enter để bỏ qua: ");
                                        startDate = sc.nextLine();
                                        if(startDate.isEmpty()) break;
                                        if(startDate.matches("\\d{4}-\\d{2}-\\d{2}")){
                                            int year = Integer.parseInt(startDate.substring(0, 4));
                                            int month = Integer.parseInt(startDate.substring(5, 7));
                                            int day = Integer.parseInt(startDate.substring(8, 10));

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
                                                break;
                                            }
                                        }
                                        else{
                                            System.err.println("Nhập sai định dang ngày. ");
                                        }
                                    }

                                    while(true){
                                        System.out.print("Ngày kết thúc dự án hoặc enter để bỏ qua: ");
                                        endDate = sc.nextLine();
                                        if(endDate.isEmpty()) break;
                                        if(endDate.matches("\\d{4}-\\d{2}-\\d{2}")){
                                            int year = Integer.parseInt(endDate.substring(0, 4));
                                            int month = Integer.parseInt(endDate.substring(5, 7));
                                            int day = Integer.parseInt(endDate.substring(8, 10));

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
                                                int check = LocalDate.parse(startDate).compareTo(temp);
                                                if(check > 0){
                                                    System.err.println("Ngày kết thúc phải sau ngày bắt đầu. ");
                                                    continue;
                                                }
                                                break;
                                            }
                                        }
                                        else{
                                            System.err.println("Nhập sai định dang ngày. ");
                                        }
                                    }

                                    while(true){
                                        System.out.print("Nhập trạng thái dự án hoặc enter để bỏ qua: ");
                                        status = sc.nextLine();
                                        if(status.isEmpty() || (status.equals(Status.RUNNING.toString()) || status.equals(Status.PLANNING.toString()) || status.equals(Status.FINISHED.toString()))) break;
                                        System.err.println("Sai định dạng, vui lòng nhập lại. ");
                                    }
                                    pm.changeProject(ma_new, ten_new, startDate, endDate, status);
                                    System.out.println("Đã cập nhật thành công. ");
                                    System.out.print("Lệnh continue để tiếp tục hoặc exit để thoát chương trình: ");
                                    String st = sc.nextLine();
                                    if(st.equals("exit")) break;
                                }
                            }
                            else{
                                System.out.printf("Không tồn tại dự án có mã %s\n", id);
                            }
                            break;
                        }
                        System.err.println("Định dạng không phù hợp. ");
                    }
                    break;
                case "4":
                    System.out.println("Danh sách dự án mà chưa có người tham gia. ");
                    pm.displayListProjectNoEmployee();
                    while(true){
                        System.out.print("Nhập mã dự án (E....): ");
                        String line = sc.nextLine();
                        Pattern p = Pattern.compile("P\\d{4}");
                        Matcher m = p.matcher(line);
                        if(m.matches()){
                            if(Project.checkById(line) != -1){
                                pm.removeProject(line);
                                System.out.println("Đã xóa thành công. ");
                                break;
                            }
                            else{
                                System.err.println("Mã không tồn tại. ");
                            }
                        }
                        else{
                            System.err.println("Mã xác thực không hợp lệ. ");
                        }
                    }
                    break;
                case "5":
                    while(true){
                        System.out.print("Nhập mã dự án (E....): ");
                        String line = sc.nextLine();
                        Pattern p = Pattern.compile("P\\d{4}");
                        Matcher m = p.matcher(line);
                        if(m.matches()){
                            if(Project.checkById(line) != -1){
                                Employee e = new Employee();
                                e.inputData(sc);
                                pm.addEmployeeIntoProjectById(line, e);
                                System.out.println("Thêm thành công. ");
                                break;
                            }
                            else{
                                System.err.println("Mã không tồn tại. ");
                            }
                        }
                        else{
                            System.err.println("Mã xác thực không hợp lệ. ");
                        }
                    }
                    break;
                case "6":
                    System.out.print("Nhập tên dự án: ");
                    String projectName = sc.nextLine();
                    pm.searchProjectByName(projectName);
                    break;
                case "7":
                    pm.listEmployeeFollowRole();
                    break;
                case "8":
                    pm.projectRunningAndAlmostExpire();
                    break;
                case "9":
                    ok = false;
                    break;
            }
            if(!ok) break;
        }
    }
}
