package put.io.testing.junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FailureOrErrorTest {
    @Test
    void test1() {
        Calculator calc = new Calculator();
        assertEquals(15, calc.multiply(3, 4), "3 * 4 powinno równać się 12");
    }

    @Test
    void test2() {
        throw new RuntimeException("Coś poszło bardzo nie tak!");
    }

    @Test
    void test3() {
        try {
            Calculator calc = new Calculator();
            assertEquals(15, calc.multiply(3, 4), "3 * 4 powinno równać się 12");
        } catch (Throwable e) {
            System.out.println("Obiekt klasy: " + e.getClass().getName());
            e.printStackTrace();
        }
    }
}
