package behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.walk_behaviour_concrete;

import behavioral_design_pattern.strategy_pattern.behaviours.WalkBehaviour;

public class BipedalWalk implements WalkBehaviour {
    @Override
    public void walk(){
        System.out.println("I can walk on two legs");
    }
}
