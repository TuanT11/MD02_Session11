package Bai5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class EmployeeManager{
    private ArrayList<Employee> listE = new ArrayList<>();

    public void addEmployee(Employee e){
        this.listE.add(e);
    }
    public void displayListEmployee(){
        for(var x : listE){
            x.displayData();
        }
    }

    public void updateInforEmployee(String id, String nameEmployee, String roleEmployee, String salaryEmployee){
        Employee e = null;
        for(var x : listE){
            if(x.getId().equals(id)){
                e = x;
            }
        }
        e.setEmployeeName(nameEmployee.isEmpty()?e.getName():nameEmployee);
        e.setRole(roleEmployee.isEmpty()?e.getRole():Role.valueOf(roleEmployee));
        e.setSalary(salaryEmployee.isEmpty()?e.getSalary():Double.parseDouble(salaryEmployee));
    }

    public void searchNameEmployee(String name){
        boolean ok = true;
        for(var x : listE){
            if(x.getName().equals(name)){
                ok = false;
                x.displayData();
            }
        }
        if(ok){
            System.out.printf("Không tồn tại nhân viên tên %s\n", name);
        }
    }

    public void removeEmployee(String id){
        Iterator<Employee> it = listE.iterator();
        while(it.hasNext()){
            Employee tmp = it.next();
            if(tmp.getId().equals(tmp)){
                it.remove();
            }
        }
    }

    public void SortEmployeeWithSalary(){
        Collections.sort(this.listE, new EmployeeComparator());
    }
}
