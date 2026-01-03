package creational_design_pattern.factory_pattern.concrete_class;

import creational_design_pattern.factory_pattern.interfaces.Burger;

public class StandardWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Preparing Standard Wheat Burger with bun, patty, cheese, and lettuce!");
    }
}
