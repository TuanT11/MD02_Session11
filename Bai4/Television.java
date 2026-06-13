package Bai4;

public class Television extends Device implements Connectable{
    Television(String name, int id){
        super(name, id);
    }
    @Override
    public String getName(){
        return this.name;
    }
    @Override
    public void turnOn(){
        System.out.printf("Đã bật thiết bị %s\n", this.name);
    }
    @Override
    public void turnOff(){
        System.out.printf("Đã tắt thiết bị %s\n", this.name);
    }
    @Override
    public void connectWifi(){
        System.out.printf("Đã kết nối wifi trên thiết bị %s\n", this.name );
    }
}
