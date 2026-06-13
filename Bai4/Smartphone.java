package Bai4;

public class Smartphone extends Device implements Connectable, Chargeable{
    Smartphone(String name, int id){
        super(name, id);
    }
    @Override
    public String getName(){
        return this.name;
    }
    @Override
    public void turnOn(){
        System.out.printf("Đã bật %s\n", this.name);
    }
    @Override
    public void turnOff(){
        System.out.printf(" Đã tắt %s\n", this.name);
    }
    @Override
    public void connectWifi(){
        System.out.printf("Đã kết nối wifi tới thiết bi %s\n", this.name);
    }

    public void charge(){
        System.out.printf("Đã sạc cho thiết bị %s\n", this.name);
    }
}
