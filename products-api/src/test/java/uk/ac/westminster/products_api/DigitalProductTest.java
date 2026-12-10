package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    // ── Discount rule: rate must be between 0 and 1 ──────────

    @Test
    void shouldApplyTwentyPercentDiscount() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 49.99, "/dl/1", 4.2);

        ebook.applyDiscount(0.20);

        assertEquals(39.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldKeepFullPriceWhenRateIsZero() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 49.99, "/dl/1", 4.2);

        ebook.applyDiscount(0.0);

        assertEquals(49.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldMakeProductFreeWhenRateIsOne() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 49.99, "/dl/1", 4.2);

        ebook.applyDiscount(1.0);

        assertEquals(0.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectRateBelowZero() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 49.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectRateAboveOne() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 49.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(1.01));
    }
}
