package Bai5.CheckException;
public class CheckNumber{
    public static boolean checkNumber(String line){
        try{
            int temp = Integer.parseInt(line);
            return true;
        } catch(NumberFormatException e){
            return false;
        }
    }
}