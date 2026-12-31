package se.bariserenkesen.plant;

public class Palm extends Plant {

    private static final double LITER_PER_METER = 0.5;
    public Palm(int id, String name, double height) {
        super(id, name, height);
    }

    @Override
    public double calculateLiquid() {
        double result = LITER_PER_METER * getHeight();
        return result;
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.TAP_WATER;
    }
}
