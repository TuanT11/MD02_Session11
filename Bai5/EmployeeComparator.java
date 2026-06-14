package Bai5;

import java.util.Comparator;

public class EmployeeComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee a, Employee b){
        if(a.getSalary() > b.getSalary()) return -1;
        else if(a.getSalary() < b.getSalary()) return 1;
        return 0;
    }
}
