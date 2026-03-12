import java.util.Scanner;

public class Bai1 {
    public boolean isValaidUsername(String name){
        if (name == null){
            return false;
        }
        int length = name.length();
        if (length< 6 || length > 20){
            return false;
        }

        if (name.contains(" ")){
            return false;
        }

        return true;
    }


}