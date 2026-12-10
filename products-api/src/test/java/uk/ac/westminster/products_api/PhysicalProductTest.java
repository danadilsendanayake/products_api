package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhysicalProductTest {

    // Boundary of the 20% cap: exactly 20% is allowed, anything above is capped.

    @Test
    void shouldApplyDiscountUpToTwentyPercent() {
        PhysicalProduct monitor = new PhysicalProduct(2L, "Monitor", 200.00, 5.4, "60x40");

        monitor.applyDiscount(0.20);

        assertEquals(160.00, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldCapDiscountAtTwentyPercentWhenRateIsHigher() {
        PhysicalProduct monitor = new PhysicalProduct(2L, "Monitor", 200.00, 5.4, "60x40");

        monitor.applyDiscount(0.21);

        assertEquals(160.00, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectRateBelowZero() {
        PhysicalProduct monitor = new PhysicalProduct(2L, "Monitor", 200.00, 5.4, "60x40");

        assertThrows(IllegalArgumentException.class,
                () -> monitor.applyDiscount(-0.01));
    }
}
