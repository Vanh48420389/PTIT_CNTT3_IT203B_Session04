import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Bai3Test {

    private Bai3 processor;

    @BeforeEach
    public void setUp() {
        processor = new Bai3();
    }

    @Test
    public void testProcessEmail_ValidEmail_ReturnsSameEmail() {
        String input = "user@gmail.com";

        String result = processor.processEmail(input);

        assertEquals("user@gmail.com", result, "Email hợp lệ ");
    }

    @Test
    public void testProcessEmail_MissingAtSymbol_ThrowsException() {
        String input = "usergmail.com";

        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(input);
        }, "Thiếu @ ");
    }

    @Test
    public void testProcessEmail_MissingDomain_ThrowsException() {
        String input = "user@";

        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(input);
        }, " thiếu tên miền ");
    }

    @Test
    public void testProcessEmail_UppercaseEmail_ReturnsLowercase() {
        String input = "Example@Gmail.com";

        String result = processor.processEmail(input);

        assertEquals("example@gmail.com", result);
    }
}