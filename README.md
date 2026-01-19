# Decorator Pattern – Starbuzz Coffee (HFDP)

This mini-project is a learning exercise inspired by **Head First Design Patterns** by Eric Freeman and Elisabeth Robson. It demonstrates the Decorator pattern using a coffee shop domain to show how behavior can be added to objects at runtime without altering their classes.

## What this project demonstrates

- Decorator pattern applied to beverages and condiments.
- Composition over inheritance for optional features and pricing.
- Extensible pricing model with centralized constants to avoid duplication.
- Clear separation between base components (coffees) and decorators (condiments).

## Why use the Decorator pattern here

- Coffee orders vary: different bases, multiple condiments, changing order counts. Decorating avoids a class explosion of combinations.
- Behavior needs to be stackable: each condiment adds description and cost by wrapping the previous component.
- Open for extension but closed for modification: new condiments can be introduced without editing existing beverage classes.

## Code structure

- `src/main/java/DecoratorPatternHFDP.java` – Console runner that assembles sample orders and prints descriptions and totals.
- `src/main/java/Starbuzz/beverages` – Abstract `Beverage` base type with size support and an abstract `cost()`.
- `src/main/java/Starbuzz/beverages/coffees` – Concrete components: `Espresso`, `DarkRoast`, `HouseBlend`, `Decaf`.
- `src/main/java/Starbuzz/beverages/condiments` – Decorators: `CondimentDecorator` plus concrete condiments `Mocha`, `Soy`, `SteamedMilk`, `Whip` that wrap another `Beverage`.
- `src/main/java/Starbuzz/constants` – Enumerations and price tables for bases and condiments to keep numbers in one place.

## How objects interact at runtime

- Client creates a base beverage (for example, `DarkRoast`).
- Each condiment constructor receives a `Beverage` and stores it as the component being wrapped.
- Calls to `getDescription()` and `cost()` walk the decorator chain from the outermost condiment down to the base, building the final description and price by accumulation.
- The runner shows three orders to illustrate single decoration and multiple stacked decorations.

## How to read the code step by step

1. Start with `Starbuzz/beverages/Beverage` to see the contract every beverage and decorator honors.
2. Skim `Starbuzz/beverages/coffees` to see simple concrete components that only set a description and return a base cost.
3. Read `Starbuzz/beverages/condiments/CondimentDecorator` to see the wrapping contract, then each concrete condiment to see how they extend description and price.
4. Finish with `DecoratorPatternHFDP` to follow the sample assembly of decorator chains.

## Pattern notes

- Participants: `Beverage` is the Component, coffee classes are Concrete Components, `CondimentDecorator` is the Decorator, and each condiment class is a Concrete Decorator.
- Control flow: client code decides the wrapping order; cost and description are computed by recursive delegation through the chain.
- Extensibility: add a new condiment by subclassing `CondimentDecorator` and forwarding calls with an added description and price.

## How this relates to real-world systems

- Similar to HTTP middleware stacks, where each layer wraps a request and adds behavior before or after delegation.
- Mirrors UI view composition, where decorators add borders, shadows, or padding without changing the core widget.
- Comparable to feature toggles in billing, where pricing adjustments are layered on top of a base plan via composable rules.

## Run the demo

- Build: `mvn clean package`
- Run: `java -cp target/classes DecoratorPatternHFDP`

The console output shows the composed descriptions and total prices for three sample orders.
