package cl.ufro.isoft.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParkingFeeCalculatorTest {

    private ParkingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ParkingFeeCalculator();
    }

    @Test
    void testInvalidMinutesBelowZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(-1, "CAR", false));
    }

    @Test
    void testInvalidMinutesAboveMax() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(1441, "CAR", false));
    }

    @Test
    void testNullVehicleType() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(60, null, false));
    }

    @Test
    void testInvalidVehicleType() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(60, "BUS", false));
    }

    @Test
    void testGracePeriodBoundaries() {
        assertEquals(0, calculator.calculate(0, "CAR", false));
        assertEquals(0, calculator.calculate(14, "CAR", false));
        assertEquals(1200, calculator.calculate(15, "CAR", false));
    }

    @Test
    void testHourRounding() {
        assertEquals(1200, calculator.calculate(60, "CAR", false));
        assertEquals(2400, calculator.calculate(61, "CAR", false));
    }

    @Test
    void testCarCapAndWeekend() {
        assertEquals(9600, calculator.calculate(480, "CAR", false));
        assertEquals(9600, calculator.calculate(540, "CAR", false));
        assertEquals(11520, calculator.calculate(480, "CAR", true));
    }

    @Test
    void testMotorcycleRateCapAndWeekend() {
        assertEquals(600, calculator.calculate(60, "MOTORCYCLE", false));
        assertEquals(4800, calculator.calculate(540, "MOTORCYCLE", false));
        assertEquals(5760, calculator.calculate(480, "MOTORCYCLE", true));
    }

    @Test
    void testPickupRateCapAndWeekend() {
        assertEquals(1500, calculator.calculate(60, "PICKUP", false));
        assertEquals(12000, calculator.calculate(540, "PICKUP", false));
        assertEquals(14400, calculator.calculate(480, "PICKUP", true));
    }
}