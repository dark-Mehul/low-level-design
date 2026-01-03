package creational_design_pattern.factory_pattern.factory_method;

import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.concrete_class.*;
import creational_design_pattern.factory_pattern.interfaces.Burger;

public class KingBurger implements BurgerFactory{
    @Override
    public Burger createBurger(MenuOption type) {
        return switch (type) {
            case BASIC -> new BasicWheatBurger();
            case STANDARD -> new StandardWheatBurger();
            case PREMIUM -> new PremiumWheatBurger();
            default -> throw new IllegalArgumentException("unknown burger type");
        };
    }
}
