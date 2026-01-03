package creational_design_pattern.factory_pattern.factory_method;

import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.concrete_class.BasicBurger;
import creational_design_pattern.factory_pattern.concrete_class.PremiumBurger;
import creational_design_pattern.factory_pattern.concrete_class.StandardBurger;
import creational_design_pattern.factory_pattern.interfaces.Burger;

public class SinghBurger implements BurgerFactory{
    @Override
    public Burger createBurger(MenuOption type) {
        return switch (type) {
            case BASIC -> new BasicBurger();
            case STANDARD -> new StandardBurger();
            case PREMIUM -> new PremiumBurger();
            default -> throw new IllegalArgumentException("unknown burger type");
        };
    }
}
