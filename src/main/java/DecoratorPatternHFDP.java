
import Starbuzz.beverages.Beverage;
import Starbuzz.beverages.coffees.DarkRoast;
import Starbuzz.beverages.coffees.Espresso;
import Starbuzz.beverages.coffees.HouseBlend;
import Starbuzz.beverages.condiments.Mocha;
import Starbuzz.beverages.condiments.Soy;
import Starbuzz.beverages.condiments.Whip;

/**
 * Simple runner that assembles sample beverages to demonstrate the Decorator
 * pattern from Head First Design Patterns. Shows how condiments wrap base
 * beverages, forming a chain that composes description and cost at runtime.
 */
public class DecoratorPatternHFDP {

    /**
     * Builds a few beverage orders, wrapping them with condiment decorators to
     * illustrate dynamic composition and cost accumulation.
     */
    public static void main(String[] args) {
        System.out.println("Decorator Pattern - Head First Design Patterns");

        Beverage beverage = new Espresso();
        System.out.println(beverage.getDescription() + " $" + beverage.cost());

        Beverage beverage2 = new DarkRoast();
        beverage2 = new Mocha(beverage2);
        beverage2 = new Mocha(beverage2);
        beverage2 = new Whip(beverage2);
        System.out.println(beverage2.getDescription() + " $" + beverage2.cost());

        Beverage beverage3 = new HouseBlend();
        beverage3 = new Soy(beverage3);
        beverage3 = new Mocha(beverage3);
        beverage3 = new Whip(beverage3);
        System.out.println(beverage3.getDescription() + " $" + beverage3.cost());
    }
}
