package structural_design_pattern.decorator_design_pattern.decorator_interfaces;

import structural_design_pattern.decorator_design_pattern.interfaces.ICharacter;

  public abstract class CharacterDecorator implements ICharacter {
     protected ICharacter character;

     public CharacterDecorator(ICharacter character) {
         this.character = character;
     }
 }
