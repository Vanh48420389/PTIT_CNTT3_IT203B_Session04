public class Bai3 {

    public String processEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email không hợp lệ thiếu ký tự @");
        }

        int atIndex = email.indexOf("@");
        if (atIndex == email.length() - 1) {
            throw new IllegalArgumentException("Email không hợp lệ thiếu tên miền");
        }

        return email.toLowerCase();
    }
}