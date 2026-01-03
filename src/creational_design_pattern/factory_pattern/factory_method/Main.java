package creational_design_pattern.factory_pattern.factory_method;

import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.interfaces.Burger;

public class Main {
    public static void main(String[] args) {
        String type = "basic";

        BurgerFactory myFactory = new SinghBurger();
        Burger burger = myFactory.createBurger(MenuOption.valueOf(type.toUpperCase()));

        if (burger != null) {
            burger.prepare();
        }

        BurgerFactory myFactory2 = new KingBurger();
        Burger burger2 = myFactory2.createBurger(MenuOption.valueOf(type.toUpperCase()));

        if (burger2 != null) {
            burger2.prepare();
        }
    }
}
