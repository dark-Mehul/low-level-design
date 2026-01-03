package creational_design_pattern.factory_pattern.simple_factory;

import creational_design_pattern.factory_pattern.MenuOption;
import creational_design_pattern.factory_pattern.interfaces.Burger;

import java.util.Scanner;

public class Main {

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String burgerType = sc.nextLine();

        BurgerFactory burgerFactory = new BurgerFactory();
       Burger burger = burgerFactory.createBurger(MenuOption.valueOf(burgerType));

       if(burger != null){
           burger.prepare();
       }




    }
}
