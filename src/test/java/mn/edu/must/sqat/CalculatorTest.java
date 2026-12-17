package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: 0-ээр үржих")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    @DisplayName("multiply: нэг нь сөрөг")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(3, -4));
    }

    @Test
    @DisplayName("multiply: хоёулаа сөрөг")
    void multiplyBothNegative() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: эерэг тоо таслагдана")
    void divideTruncates() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоо 0 руу таслагдана")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хуваагч 1 ба -1")
    void divideByOneAndMinusOne() {
        assertEquals(7, calc.divide(7, 1));
        assertEquals(-7, calc.divide(7, -1));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад алдаа")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }
}
