package behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.walk_behaviour_concrete;

import behavioral_design_pattern.strategy_pattern.behaviours.WalkBehaviour;

public class DisabledWalk implements WalkBehaviour {

    @Override
    public void walk(){
        System.out.println("i can't walk");
    }
}
