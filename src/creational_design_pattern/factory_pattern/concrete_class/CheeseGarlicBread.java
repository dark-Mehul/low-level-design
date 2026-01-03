package creational_design_pattern.factory_pattern.concrete_class;

import creational_design_pattern.factory_pattern.interfaces.GarlicBread;

public class CheeseGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("Preparing Cheese Garlic Bread with extra cheese and butter!");
    }
}
