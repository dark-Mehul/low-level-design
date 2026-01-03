package creational_design_pattern.factory_pattern.abstract_factory_pattern;

import creational_design_pattern.factory_pattern.GarlicBreadType;
import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.concrete_class.*;
import creational_design_pattern.factory_pattern.interfaces.Burger;
import creational_design_pattern.factory_pattern.interfaces.GarlicBread;

public class KingMealFactory implements MealFactory{
    @Override
    public Burger createBurger(MenuOption type) {
        return switch (type) {
            case BASIC ->  new BasicWheatBurger();
            case STANDARD ->  new StandardWheatBurger();
            case PREMIUM ->  new PremiumWheatBurger();
            default -> throw new IllegalArgumentException("unknown burger type");
        };
    }

    @Override
    public GarlicBread createGarlicBread(GarlicBreadType type) {
        return switch (type) {
            case BASIC ->  new BasicWheatGarlicBread();
            case CHEESE ->  new CheeseWheatGarlicBread();
            default -> throw new IllegalArgumentException("unknown garlic Bread type");
        };
    }
}
