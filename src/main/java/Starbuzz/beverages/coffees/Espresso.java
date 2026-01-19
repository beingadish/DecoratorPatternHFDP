package Starbuzz.beverages.coffees;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CoffeePrices;

/**
 * Concrete component representing a plain espresso. Acts as the base object
 * that can be decorated with condiments.
 */
public class Espresso extends Beverage {

    public Espresso() {
        description = "Espresso";
    }

    @Override
    public double cost() {
        return CoffeePrices.ESPRESSO;
    }
}
