package creational_design_pattern.factory_pattern.abstract_factory_pattern;

import creational_design_pattern.factory_pattern.GarlicBreadType;
import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.interfaces.Burger;
import creational_design_pattern.factory_pattern.interfaces.GarlicBread;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String burgerType = sc.nextLine();
        String garlicBreadType = sc.nextLine();

        MealFactory mealFactory = new SinghMealFactory();
        Burger burger = mealFactory.createBurger(MenuOption.valueOf(burgerType.toUpperCase()));
        GarlicBread garlicBread = mealFactory.createGarlicBread(GarlicBreadType.valueOf(garlicBreadType.toUpperCase()));

        if (burger != null) burger.prepare();
        if (garlicBread != null) garlicBread.prepare();

        MealFactory mealFactory2 = new KingMealFactory();
        Burger burger2 = mealFactory2.createBurger(MenuOption.valueOf(burgerType.toUpperCase()));
        GarlicBread garlicBread2 = mealFactory2.createGarlicBread(GarlicBreadType.valueOf(garlicBreadType.toUpperCase()));

        if (burger2 != null) burger2.prepare();
        if (garlicBread2 != null) garlicBread2.prepare();

    }
}
