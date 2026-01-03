package creational_design_pattern.factory_pattern.factory_method;

import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.interfaces.Burger;

public interface BurgerFactory {
     Burger createBurger(MenuOption type);


}
