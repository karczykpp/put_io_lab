package put.io.testing.audiobooks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AudiobookPriceCalculatorTest {
    private AudiobookPriceCalculator calculator;
    private Audiobook audiobook;
    @Test
    void isSubscriber() {
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();
        Customer customer = new Customer("Jan", Customer.LoyaltyLevel.STANDARD, true);
        double price = calculator.calculate(customer, audiobook);
        assertEquals(0.0, price);
    }

    @Test
    void silverSub() {
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();
        audiobook = new Audiobook("Harry Potter", 100.0);
        Customer customer = new Customer("Jan", Customer.LoyaltyLevel.SILVER, false);
        double price = calculator.calculate(customer, audiobook);
        assertEquals(90.0, price);
    }

    @Test
    void goldSub() {
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();
        audiobook = new Audiobook("Harry Potter", 100.0);
        Customer customer = new Customer("Jan", Customer.LoyaltyLevel.GOLD, false);
        double price = calculator.calculate(customer, audiobook);
        assertEquals(80.0, price);
    }

    @Test
    void standardSub() {
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();
        audiobook = new Audiobook("Harry Potter", 100.0);
        Customer customer = new Customer("Jan", Customer.LoyaltyLevel.STANDARD, false);
        double price = calculator.calculate(customer, audiobook);
        assertEquals(100.0, price);
    }

}