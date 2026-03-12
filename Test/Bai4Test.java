import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Bai4Test {

    private Bai4 evaluator;

    @BeforeEach
    public void setUp() {
        evaluator = new Bai4();
    }

    @Test
    public void testPasswordStrength_Manh() {
        assertEquals("Mạnh", evaluator.evaluatePasswordStrength("Abc123!@"),
                " Đủ chữ hoa, thường, số, đặc biệt và >= 8 ký tự");
    }

    @Test
    public void testPasswordStrength_TrungBinh() {
        assertAll("Kiểm tra nhóm mật khẩu mức Trung bình",
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("abc123!@"), "TC02: Thiếu chữ hoa"),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("ABC123!@"), "TC03: Thiếu chữ thường"),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("Abcdef!@"), "TC04: Thiếu số"),
                () -> assertEquals("Trung bình", evaluator.evaluatePasswordStrength("Abc12345"), "TC05: Thiếu ký tự đặc biệt")
        );
    }

    @Test
    public void testPasswordStrength_Yeu() {
        assertAll("Kiểm tra nhóm mật khẩu mức Yếu",
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("Ab1!"), "TC06: Quá ngắn (<8 ký tự)"),
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("password"), "TC07: Chỉ có chữ thường"),
                () -> assertEquals("Yếu", evaluator.evaluatePasswordStrength("ABC12345"), "TC08: Chỉ có chữ hoa và số")
        );
    }
}