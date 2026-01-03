package behavioral_design_pattern.strategy_pattern;

import behavioral_design_pattern.strategy_pattern.behaviours.FlyBehaviour;
import behavioral_design_pattern.strategy_pattern.behaviours.TalkBehaviour;
import behavioral_design_pattern.strategy_pattern.behaviours.WalkBehaviour;

public abstract class Robot {
    // Composition: Robot HAS-A Behavior
    protected WalkBehaviour walkBehavior;
    protected FlyBehaviour flyBehavior;
    protected TalkBehaviour talkBehavior;

    public Robot(WalkBehaviour walkBehavior, FlyBehaviour flyBehavior, TalkBehaviour talkBehavior) {
        this.walkBehavior = walkBehavior;
        this.flyBehavior = flyBehavior;
        this.talkBehavior = talkBehavior;
    }

    // --- DELEGATION METHODS ---
    public void performWalk() {
        walkBehavior.walk();
    }

    public void performTalk() {
        talkBehavior.talk();
    }

    public void performFly() {
        flyBehavior.fly();
    }

    // --- SDE-2 UPGRADE: DYNAMIC SETTERS ---
    // These allow us to change behavior at runtime (without creating new objects)
    public void setWalkBehavior(WalkBehaviour wb) {
        this.walkBehavior = wb;
    }

    public void setFlyBehavior(FlyBehaviour fb) {
        this.flyBehavior = fb;
    }

    public abstract void projection();
}
