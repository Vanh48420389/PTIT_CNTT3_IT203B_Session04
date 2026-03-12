import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Bai2Test {

    @Test
    public void testCheck1() throws IllegalAccessException {
        Bai2 bai2 = new Bai2();
        int age = 18;

        boolean result = bai2.checkAge(age);
        assertEquals(true, result, "Đủ 18 tuổi , đã được đi tù ");
    }

    @Test
    public void testCheck2() throws IllegalAccessException {
        Bai2 bai2 = new Bai2();
        int age = 17;

        boolean result = bai2.checkAge(age);

        assertEquals(false, result, "Dưới 17 tuổi chưa phải vào tù");
    }

    @Test
    public void testCheck3() {
        Bai2 bai2 = new Bai2();
        int age = -1;

        assertThrows(IllegalArgumentException.class, () -> {
            bai2.checkAge(age);
        }, "Tuổi âm ");
    }
}