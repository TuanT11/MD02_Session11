package Bai3;

public abstract class Employee{
    protected String name;
    protected int id;

    Employee(String name, int id){
        this.name = name;
        this.id = id;
    }

    public abstract double calculateSalary();
    void showInfor(){
        System.out.println(this.name + " " + this.id);
    }
}
