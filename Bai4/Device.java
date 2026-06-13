package Bai4;

public abstract class Device{
    protected int id;
    protected String name;

    public Device(String name, int id){
        this.name = name;
        this.id = id;
    }

    public abstract void turnOn();
    public abstract void turnOff();
    public abstract String getName();
}
