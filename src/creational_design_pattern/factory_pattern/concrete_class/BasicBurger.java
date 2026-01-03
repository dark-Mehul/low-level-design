package creational_design_pattern.factory_pattern.concrete_class;

import creational_design_pattern.factory_pattern.interfaces.Burger;

public class BasicBurger implements Burger {

    @Override
    public void prepare(){
        System.out.println("Preparing Basic Burger with bun, patty, and ketchup");
    }
}
