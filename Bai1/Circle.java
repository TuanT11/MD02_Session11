package Bai1;

public class Circle extends Shape implements Drawable{
    private double radius;
    Circle(String name, double radius){
        super(name);
        this.radius = radius;
    }
    @Override
    public double getArea(){
        return Double.parseDouble(String.format("%.2f", Math.PI * this.radius));
    }
    @Override
    public double getPerimeter(){
        return Double.parseDouble(String.format("%.2f", 2 * Math.PI * this.radius));
    }

    public void draw(){
        System.out.printf("%s drawed by a red color.", this.name);
    }

}
