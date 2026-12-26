package se.bariserenkesen.plant;

// Interface: every plant must have these methods to calculate its liquid.
public interface LiquidCalculator {
    double calculateLiquid();
    LiquidType getLiquidType();
}
