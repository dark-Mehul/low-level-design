package creational_design_pattern.factory_pattern.abstract_factory_pattern;

import creational_design_pattern.factory_pattern.GarlicBreadType;
import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.interfaces.Burger;
import creational_design_pattern.factory_pattern.interfaces.GarlicBread;

public interface MealFactory {
    Burger createBurger(MenuOption type);
    GarlicBread createGarlicBread(GarlicBreadType type);
}
