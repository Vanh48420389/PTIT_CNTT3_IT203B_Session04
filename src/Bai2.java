public class Bai2 {
    public boolean checkAge(int age) throws IllegalAccessException {
        if (age <= 18){
            return false;
        }
        if (age < 0){
            throw new IllegalAccessException("tuoi khong duoc nho hon 0");
        }

        return true;

    }
}
