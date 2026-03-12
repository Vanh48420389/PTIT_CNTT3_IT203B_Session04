public class Calculate570 {
    public static int plus(int a, int b){
        return a+b;
    }
    public static int minus(int a, int b){
        return a-b;
    }
    public  static int multi(int a, int b){
        return a*b;
    }
    public static double devive(int a, int b) throws IllegalAccessException {
        if (b == 0){
            throw new IllegalAccessException("Khong the chia cho 0");
        }
        return (double) a/b;
    }
    public static void main(String[] args) {

    }
}
