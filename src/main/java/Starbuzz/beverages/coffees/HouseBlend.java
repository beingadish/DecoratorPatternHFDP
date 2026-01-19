package Starbuzz.beverages.coffees;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CoffeePrices;

/**
 * Concrete component for the house blend option. Serves as a base beverage that
 * can be layered with condiment decorators.
 */
public class HouseBlend extends Beverage {

    public HouseBlend() {
        description = "House Blend Coffee";
    }

    @Override
    public double cost() {
        return CoffeePrices.HOUSE_BLEND;
    }
}
