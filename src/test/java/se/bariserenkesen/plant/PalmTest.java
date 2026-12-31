package se.bariserenkesen.plant;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PalmTest {

    Plant palm1 = new Palm(1, "Laura", 3);

    @Test
    public void testLiquidType() {
        LiquidType resultLiquidType = palm1.getLiquidType();
        assertEquals(LiquidType.TAP_WATER, resultLiquidType);
    }

    @Test
    public void testCalculateLiquid() {
        double resultLiquid = palm1.calculateLiquid();
        assertEquals(1.5, resultLiquid);
    }
}
