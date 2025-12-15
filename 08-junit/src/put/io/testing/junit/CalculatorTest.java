package put.io.testing.junit;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddBeforeEach() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    public void testMultiplyBeofreEatch() {
        assertEquals(12, calculator.multiply(3, 4));
    }

    @Test
    void testMultiply() {
        Calculator calc = new Calculator();
        assertEquals(12, calc.multiply(3, 4), "3 * 4 powinno równać się 12");
        assertEquals(0, calc.multiply(5, 0), "5 * 0 powinno równać się 0");
    }

    @Test
    void testAddNumbersThrowException() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3), "2 + 3 powinno równać się 5");
        assertEquals(-2, calc.add(-5, 3), "-5 + 3 powinno równać się -2");
    }

    @Test
    void testAddPositiveNumber() {
        Calculator calc = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> {calc.addPositiveNumbers(-5,-2);});
    }

}