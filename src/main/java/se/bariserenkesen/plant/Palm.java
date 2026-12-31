package se.bariserenkesen.plant;

public class Palm extends Plant {
    public Palm(int id, String name, double height) {
        super(id, name, height);
    }

    @Override
    public double calculateLiquid() {
        double result = 0.5 * getHeight();
        return result;
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.TAP_WATER;
    }
}
