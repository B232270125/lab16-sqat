package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Спецификациас гаргасан зааг утгын тестүүд (test-design.md, T1-T21).
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "basePrice({0}) = {1}")
    @DisplayName("basePrice: ангиудын зааг утгууд")
    @CsvSource({
        "0, 0",
        "5, 0",
        "6, 5000",
        "17, 5000",
        "18, 10000",
        "64, 10000",
        "65, 4000",
        "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest(name = "basePrice({0}) exception")
    @DisplayName("basePrice: хүчингүй нас exception")
    @ValueSource(ints = {-1, 121})
    void basePriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));

    }

    @ParameterizedTest(name = "finalPrice({0}, {1}, {2}) = {3}")
    @DisplayName("finalPrice: амралтын нэмэгдэл ба бүлгийн хөнгөлөлт")
    @CsvSource({
        "30, false, 1, 10000",
        "30, true, 1, 12000",
        "30, false, 9, 10000",
        "30, false, 10, 8500",
        "30, true, 10, 10200",
        "10, true, 1, 6000",
        "10, true, 10, 5100",
        "70, true, 1, 4800",
        "70, true, 10, 4080",
        "3, true, 10, 0"
    })
    void finalPriceCombinations(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest(name = "finalPrice groupSize={0} exception")
    @DisplayName("finalPrice: хүчингүй бүлгийн хэмжээ exception")
    @ValueSource(ints = {0, -1})
    void finalPriceInvalidGroupThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, groupSize));
    }
}
