package structural_design_pattern.decorator_design_pattern.decorator_concrete_impl;

import structural_design_pattern.decorator_design_pattern.decorator_interfaces.CharacterDecorator;
import structural_design_pattern.decorator_design_pattern.interfaces.ICharacter;

public class GunPowerUp extends CharacterDecorator {
    public GunPowerUp(ICharacter character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities()+" with GunPowerUp";
    }
}
