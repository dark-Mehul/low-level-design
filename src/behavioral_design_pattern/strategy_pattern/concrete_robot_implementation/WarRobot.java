package behavioral_design_pattern.strategy_pattern.concrete_robot_implementation;

import behavioral_design_pattern.strategy_pattern.Robot;
import behavioral_design_pattern.strategy_pattern.behaviours.FlyBehaviour;
import behavioral_design_pattern.strategy_pattern.behaviours.TalkBehaviour;
import behavioral_design_pattern.strategy_pattern.behaviours.WalkBehaviour;

public class WarRobot extends Robot {

    public WarRobot(WalkBehaviour walkBehavior, FlyBehaviour flyBehavior, TalkBehaviour talkBehavior) {
        super(walkBehavior, flyBehavior, talkBehavior);
    }

    @Override
    public void projection() {
        System.out.println("--- Unit 734 (War Class) ---");
    }
}
