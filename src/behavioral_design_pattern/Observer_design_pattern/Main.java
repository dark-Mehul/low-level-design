package behavioral_design_pattern.Observer_design_pattern;

import behavioral_design_pattern.Observer_design_pattern.concrete_classes.Channel;
import behavioral_design_pattern.Observer_design_pattern.concrete_classes.Subscriber;

public class Main {
    public static void main(String[] args){
        Channel channel = new Channel("CoderArmy");

        Subscriber subs1 = new Subscriber("mehul",channel);
        Subscriber subs2 = new Subscriber("rahul",channel);

        channel.subscribe(subs1);
        channel.subscribe(subs2);

        channel.uploadVideo("Observer design Pattern");


        channel.unsubscribe(subs2);

        channel.uploadVideo("Decorator Pattern Tutorial");
    }
}
