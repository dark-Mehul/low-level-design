package behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.fly_behaviour_concrete;

import behavioral_design_pattern.strategy_pattern.behaviours.FlyBehaviour;

public class JetPackFly implements FlyBehaviour {

    @Override
    public void fly(){
        System.out.println("jet pack fly behaviour");
    }
}
