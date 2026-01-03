package creational_design_pattern.factory_pattern.concrete_class;

import creational_design_pattern.factory_pattern.interfaces.Burger;

public class StandardBurger implements Burger {
    @Override
    public void prepare(){
        System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");

    }
}
