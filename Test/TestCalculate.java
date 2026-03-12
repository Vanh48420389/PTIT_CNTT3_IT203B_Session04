import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestCalculate {
    @Test
    @DisplayName("Kiem thu pheps cong")
    public void testFeatureAdd(){
        // assertEqual
        int result = Calculate570.plus(10,5);
        Assertions.assertEquals(15,result);
        // true
        // false
        // null
        // notnull
        // throws
        // array equal

    }
    @Test
    public void testMinus(){
        int result = Calculate570.minus(9,3);
        Assertions.assertEquals(2,result);
    }
    @Test
    public void testMulti(){
        int result = Calculate570.multi(2,4);
        Assertions.assertEquals(8,result);
    }
    @Test
    public void testDevive() throws IllegalAccessException {
        double result = Calculate570.devive(2,0);
        Assertions.assertEquals(8,result);
    }

}
