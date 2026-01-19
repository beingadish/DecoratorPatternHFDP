package Starbuzz.beverages.condiments;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CondimentPrices;

/**
 * Concrete decorator that adds mocha flavor and its cost to a beverage. Wraps
 * another {@link Beverage} and appends descriptive text and pricing.
 */
public class Mocha extends CondimentDecorator {

    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Mocha";
    }

    @Override
    public double cost() {
        return beverage.cost() + CondimentPrices.MOCHA;
    }
}
