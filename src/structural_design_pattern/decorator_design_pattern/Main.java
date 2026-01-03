package structural_design_pattern.decorator_design_pattern;

import structural_design_pattern.decorator_design_pattern.concrete_classes.Mario;
import structural_design_pattern.decorator_design_pattern.decorator_concrete_impl.GunPowerUp;
import structural_design_pattern.decorator_design_pattern.decorator_concrete_impl.HeightUp;
import structural_design_pattern.decorator_design_pattern.decorator_concrete_impl.StarPowerUp;
import structural_design_pattern.decorator_design_pattern.interfaces.ICharacter;

public class Main {
    public static void main(String []args){
        //creating a basic mario character
        ICharacter mario = new Mario();
        System.out.println("Basic Character: "+ mario.getAbilities());

        mario = new HeightUp(mario);
        System.out.println("After HeightUp : "+ mario.getAbilities());

        mario = new GunPowerUp(mario);
        System.out.println("After GunPowerUp : "+ mario.getAbilities());

        mario = new StarPowerUp(mario);
        System.out.println("After StarPowerUp : "+ mario.getAbilities());


    }
}
