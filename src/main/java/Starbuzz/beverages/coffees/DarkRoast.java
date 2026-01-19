package Starbuzz.beverages.coffees;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CoffeePrices;

/**
 * Concrete component for a dark roast beverage. Provides a base description and
 * price that condiment decorators can extend.
 */
public class DarkRoast extends Beverage {

    public DarkRoast() {
        description = "Dark Roast Coffee";
    }

    @Override
    public double cost() {
        return CoffeePrices.DARK_ROAST;
    }
}
