package Starbuzz.beverages.condiments;

import Starbuzz.beverages.Beverage;
import Starbuzz.constants.prices.CondimentPrices;

/**
 * Concrete decorator for soy flavoring. Enriches the wrapped beverage with
 * descriptive text and adds the soy surcharge to the running total.
 */
public class Soy extends CondimentDecorator {

    public Soy(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Soy";
    }

    @Override
    public double cost() {
        return beverage.cost() + CondimentPrices.SOY;
    }
}
