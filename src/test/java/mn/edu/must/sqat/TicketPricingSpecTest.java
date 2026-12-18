package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 0",
        "4, 0",
        "5, 0",
        "6, 5000",
        "7, 5000",
        "16, 5000",
        "17, 5000",
        "18, 10000",
        "19, 10000",
        "63, 10000",
        "64, 10000",
        "65, 4000",
        "66, 4000",
        "119, 4000",
        "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-2, 121, 122})
    void invalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.basePrice(age));
    }

    @ParameterizedTest
    @CsvSource({
        "30, false, 1, 10000",
        "30, false, 2, 10000",
        "30, false, 8, 10000",
        "30, false, 9, 10000",
        "30, false, 11, 8500",
        "30, true, 1, 12000",
        "30, true, 9, 12000",
        "30, true, 10, 10200",
        "12, true, 10, 5100",
        "70, true, 10, 4080",
        "3, true, 10, 0"
    })
    void finalPriceMatchesSpecification(
            int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 121})
    void finalPriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(age, false, 1));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1})
    void negativeGroupSizeThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, groupSize));
    }
}
