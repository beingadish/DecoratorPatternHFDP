package Starbuzz.beverages.condiments;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CondimentPrices;

/**
 * Concrete decorator that layers steamed milk on top of a beverage, updating
 * both the description and the price.
 */
public class SteamedMilk extends CondimentDecorator {

    public SteamedMilk(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Steamed Milk";
    }

    @Override
    public double cost() {
        return beverage.cost() + CondimentPrices.STEAMED_MILK;
    }
}
