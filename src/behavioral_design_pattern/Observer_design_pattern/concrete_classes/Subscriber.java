package behavioral_design_pattern.Observer_design_pattern.concrete_classes;

import behavioral_design_pattern.Observer_design_pattern.interfaces.IChannel;
import behavioral_design_pattern.Observer_design_pattern.interfaces.ISubscriber;

public class Subscriber implements ISubscriber {
    private String name;
    private IChannel channel;

    public Subscriber(String name, IChannel channel) {
        this.name = name;
        this.channel = channel;
    }

    @Override
    public void update() {

        System.out.println("Hey " + name + "," + channel.getVideoData());
    }
}
