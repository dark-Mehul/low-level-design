package creational_design_pattern.factory_pattern.concrete_class;

import creational_design_pattern.factory_pattern.interfaces.Burger;

public class PremiumBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }

}
