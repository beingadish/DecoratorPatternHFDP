package Starbuzz.beverages;

import Starbuzz.constants.coffeesize.Size;

/**
 * Base component in the Decorator pattern representing any sellable beverage.
 * Subclasses provide concrete descriptions and pricing, while decorators wrap
 * this type to add condiments and adjust pricing without modifying existing
 * beverages. Size is included to illustrate how shared state can flow through
 * decorators if later needed for pricing rules.
 */
public abstract class Beverage {

    Size size = Size.TALL;
    public String description = "Unknown Beverage";

    /**
     * Human friendly description of the beverage including any decorations
     * applied by condiment decorators.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Calculates total price for the current beverage configuration.
     */
    public abstract double cost();

    /**
     * Returns the configured size, which decorators can read to alter pricing.
     */
    public Size getSize() {
        return size;
    }

    /**
     * Sets the beverage size so the entire decorator chain can honor it.
     */
    public void setSize(Size size) {
        this.size = size;
    }
}
