package Bai1;

public abstract class Shape{
    protected String name;
    Shape(String name){
        this.name = name;
    }
    abstract double getArea();
    abstract double getPerimeter();
    void displayInfor(){
        System.out.printf("Shape is a %s, Area is %.2f, Perimeter is %.2f\n", this.name, getArea(), getPerimeter());
    }
}
