package behavioral_design_pattern.strategy_pattern;

import behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.fly_behaviour_concrete.JetPackFly;
import behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.fly_behaviour_concrete.NoFly;
import behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.talk_behaviour_concrete.StandardVocalTalk;
import behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.walk_behaviour_concrete.BipedalWalk;
import behavioral_design_pattern.strategy_pattern.concrete_behaviour_implementation.walk_behaviour_concrete.DisabledWalk;
import behavioral_design_pattern.strategy_pattern.concrete_robot_implementation.WarRobot;

public class RobotSimulation {
    public static void main(String []args){
        WarRobot unit734 = new WarRobot(new BipedalWalk(),new JetPackFly(),new StandardVocalTalk());
        unit734.projection();
        unit734.performWalk();
        unit734.performTalk();
        unit734.performFly();

        System.out.println("Robot damaged in batted. Jetpack destroyed");

        unit734.setFlyBehavior(new NoFly());
        unit734.setWalkBehavior(new DisabledWalk());
        unit734.performWalk();
        unit734.performFly();

    }
}
