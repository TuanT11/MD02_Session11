package Bai3;

public class PartTimeEmployee extends Employee{
    private int workingHours;
    private double hourlyRate;
    PartTimeEmployee(String name, int id, int workingHours, double hourlyRate){
        super(name, id);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary(){
        return this.workingHours * this.hourlyRate;
    }
    @Override
    public void showInfor(){
        super.showInfor();
        System.out.printf("Số giờ làm: %d\n", this.workingHours);
        System.out.printf("Lương theo giờ: %.2f\n", this.hourlyRate);
    }
}
