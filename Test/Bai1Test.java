import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Bai1Test {
    @Test
    public void TestBai1_Lan1(){
        Bai1 validator = new Bai1();
        String input = "user123";

        boolean result = validator.isValaidUsername(input);
        assertTrue(result,"Hop le");
    }
    @Test
    public void Testbai1_Lan2() {
        Bai1 validator = new Bai1();
        String input = "abc";

        boolean result = validator.isValaidUsername(input);

        assertFalse(result, "qua Ngan");
    }

    @Test
    public void Testbai1_Lan3() {
        Bai1 validator = new Bai1();
        String input = "user name";

        boolean result = validator.isValaidUsername(input);

        assertFalse(result, "khong duoc chua khoang trang");
    }


}
