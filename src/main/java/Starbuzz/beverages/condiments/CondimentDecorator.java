package Starbuzz.beverages.condiments;

import Starbuzz.beverages.Beverage;

/**
 * Abstract decorator that wraps a {@link Beverage} to add flavorings without
 * changing the underlying beverage classes. Concrete condiments keep a
 * reference to the wrapped beverage and enrich description and price.
 */
public abstract class CondimentDecorator extends Beverage {

    /**
     * Component being decorated. Each condiment forwards calls down the chain
     * and adds its own contribution.
     */
    Beverage beverage;

    /**
     * Builds the composed description including this condiment.
     */
    public abstract String getDescription();
}
