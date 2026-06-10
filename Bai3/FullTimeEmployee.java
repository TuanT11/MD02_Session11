package Bai3;

public class FullTimeEmployee extends Employee implements BonusEligible{
    private double baseSalary;
    public FullTimeEmployee(String name, int id, double baseSalary){
        super(name, id);
        this.baseSalary = baseSalary;
    }
    @Override
    public double calculateSalary(){
        return this.baseSalary;
    }

    public double calculateBonus(){
        return this.baseSalary * 0.1d;
    }
    @Override
    public void showInfor(){
        super.showInfor();
        System.out.printf("Lương cơ bản: %.2f\n", calculateSalary());
        System.out.printf("Thưởng: %.2f\n", calculateBonus());
    }

}
