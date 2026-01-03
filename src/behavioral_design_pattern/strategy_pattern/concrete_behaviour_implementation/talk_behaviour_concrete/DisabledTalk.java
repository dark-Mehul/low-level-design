package behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.talk_behaviour_concrete;

import behavioral_design_pattern.strategy_pattern.behaviours.TalkBehaviour;

public class DisabledTalk implements TalkBehaviour {

    @Override
    public void talk(){
        System.out.println("i can't talk");
    }
}
