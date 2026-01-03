package structural_design_pattern.decorator_design_pattern.concrete_classes;

import structural_design_pattern.decorator_design_pattern.interfaces.ICharacter;

public class Mario implements ICharacter {
    @Override
    public String getAbilities() {
        return "Mario";
    }
}
