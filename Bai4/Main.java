package Bai4;
import java.util.Scanner;

public class Main{
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        Device[] d = new Device[3];
        d[0] = new Smartphone("Iphone", 100);
        d[1] = new Television("Samsung", 200);
        d[2] = new Laptop("Acer", 500);

        while(true){
            System.out.println("Thao tác thiết bị");
            System.out.println("1. Bật/ tắt thiết bị");
            System.out.println("2. Kiểm tra Wifi");
            System.out.println("3. Kiểm tra sạc. ");
            System.out.println("0. Thoát chương trình. ");
            System.out.println("Lựa chọn của bạn: ");
            String option = sc.nextLine();
            switch(option){
                case "1":
                    while(true){
                        System.out.println("1. Bật toàn bộ thiết bị. ");
                        System.out.println("2. Tắt toàn bộ thiết bị. ");
                        System.out.print("Lựa chọn của bạn hoặc bỏ trống để thoát: ");
                        String opt = sc.nextLine();
                        if(opt.isEmpty()) break;
                        switch(opt){
                            case "1":
                                for(var x: d){
                                    x.turnOn();
                                }
                                break;
                            case "2":
                                for(var x : d){
                                    x.turnOff();
                                }
                                break;
                            default:
                                System.out.println("Nhập sai lệnh, hãy nhập lại. ");
                        }
                    }
                    break;
                case "2":
                    for(var x : d){
                        if(x instanceof Connectable){
                            Connectable temp = (Connectable) x;
                            temp.connectWifi();
                        }
                        else{
                            System.out.println(x.getName() + " không hỡ trợ Wifi");
                        }
                    }
                    break;
                case "3":
                    for(var x : d){
                        if(x instanceof Chargeable){
                            Chargeable c = (Chargeable) x;
                            c.charge();
                        }
                        else{
                            System.out.println(x.getName() + " không hỗ trợ sạc. ");
                        }
                    }
                    break;
                case "0":
                    System.out.println("Good bye !");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Nhập lại hệ thống. ");
            }
        }
    }
}
