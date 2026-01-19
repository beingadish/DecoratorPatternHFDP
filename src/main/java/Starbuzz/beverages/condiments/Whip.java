package Starbuzz.beverages.condiments;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CondimentPrices;

/**
 * Concrete decorator that adds whipped cream to the beverage chain, affecting
 * both description and price.
 */
public class Whip extends CondimentDecorator {

    public Whip(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whip";
    }

    @Override
    public double cost() {
        return beverage.cost() + CondimentPrices.WHIP;
    }
}
