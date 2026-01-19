package Starbuzz.beverages.coffees;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CoffeePrices;

/**
 * Concrete component representing a decaf option. Works as a base beverage
 * before any condiment decorators are applied.
 */
public class Decaf extends Beverage {

    public Decaf() {
        description = "Decaf Coffee";
    }

    @Override
    public double cost() {
        return CoffeePrices.DECAF;
    }
}
