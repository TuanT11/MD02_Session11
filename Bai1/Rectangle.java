package Bai1;

public class Rectangle extends Shape implements Drawable{
    private double width;
    private double height;

    Rectangle(String name, double width, double height){
        super(name);
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea(){
        return Double.parseDouble(String.format("%.2f", this.width * this.height));
    }

    public double getPerimeter(){
        return Double.parseDouble(String.format("%.2f", 2 * (this.width + this.height)));
    }

    public void draw(){
        System.out.printf("%s drawed by red color. ", this.name);
    }
}
