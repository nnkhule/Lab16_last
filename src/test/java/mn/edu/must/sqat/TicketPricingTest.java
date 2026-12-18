package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * ЭХЛЭЛИЙН тестүүд — ангиудын ДУНДААС авсан "аюулгүй" утгууд.
 *
 * <p>Эдгээр бүгд ногоон. Гэхдээ Лаб 9, 11-ийн сургамжийг сана:
 * хамралт өндөр, тест ногоон байлаа гээд код зөв гэсэн үг БИШ.
 * Таны ажил: спецификациас ЗААГ утгын тестүүд нэмж зөрүүг илрүүлэх.</p>
 */
class TicketPricingTest {

    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("basePrice: багачууд (3 нас) үнэгүй")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("basePrice: хүүхэд (12 нас) 5000")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("basePrice: том хүн (30 нас) 10000")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("basePrice: ахмад (70 нас) 4000")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("basePrice: сөрөг нас exception")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("finalPrice: groupSize 0 exception")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("finalPrice: амралтын өдөр үнэ нэмэгддэг (СУЛ тест!)")
    void weekendCostsMore() {
        // Лаб 11-ийн 'сул assert'-ын жишээ: чиглэлийг л шалгаж байна, ХЭМЖЭЭГ биш.
        // Спецификаци яг хэд гэж хэлж байгааг тестээр шалгах нь ТАНЫ даалгавар.
        assertTrue(tp.finalPrice(30, true, 1) > tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("finalPrice: 10 хүний бүлэг, энгийн өдөр 8500")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @ParameterizedTest(name = "age={0}, expected={1}")
    @CsvSource({
        "0, 0", "1, 0", "4, 0", "5, 0",
        "6, 5000", "7, 5000", "16, 5000", "17, 5000",
        "18, 10000", "19, 10000", "63, 10000", "64, 10000",
        "65, 4000", "66, 4000", "119, 4000", "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @Test
    void ageAboveMaximumThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    void negativeGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, -1));
    }

    @ParameterizedTest(name = "age={0}, weekend={1}, group={2}, expected={3}")
    @CsvSource({
        "30, false, 1, 10000", "30, true, 1, 12000",
        "30, false, 2, 10000", "30, false, 8, 10000",
        "30, false, 9, 10000", "30, false, 11, 8500",
        "30, true, 9, 12000", "30, true, 10, 10200",
        "5, true, 10, 0", "12, true, 10, 5100", "70, true, 10, 4080"
    })
    void finalPriceByDayAndGroup(int age, boolean weekend, int size, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, size));
    }

    @Test
    void groupDiscountNeverRaisesPrice() {
        for (int age = 0; age <= 120; age++) {
            for (boolean weekend : new boolean[] {false, true}) {
                String context = "age=" + age + ", weekend=" + weekend;
                int regular = tp.finalPrice(age, weekend, 9);
                int discounted = tp.finalPrice(age, weekend, 10);
                assertTrue(discounted >= 0 && discounted <= regular, context);
                assertEquals(regular * 85 / 100, discounted, context);
            }
        }
    }
}
