import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CurrencyConverterTest {

    CurrencyConverter c = new CurrencyConverter();

    @Test
    void testRupeeToDollar() {
        assertEquals(12.04, c.rupeeToDollar(1000), 0.1);
    }

    @Test
    void testDollarToRupee() {
        assertEquals(8300, c.dollarToRupee(100), 0.1);
    }

    @Test
    void testRupeeToEuro() {
        assertEquals(11.11, c.rupeeToEuro(1000), 0.1);
    }

    @Test
    void testEuroToRupee() {
        assertEquals(9000, c.euroToRupee(100), 0.1);
    }
}