package behavioral_design_pattern.Observer_design_pattern;

import behavioral_design_pattern.Observer_design_pattern.concrete_classes.Channel;
import behavioral_design_pattern.Observer_design_pattern.concrete_classes.SafeChannel;
import behavioral_design_pattern.Observer_design_pattern.concrete_classes.Subscriber;

public class LapsedListenerDemo {

    public static void main(String[] args) {
        //Channel coderArmy = new Channel("CoderArmy");
        SafeChannel coderArmy = new SafeChannel("CoderArmy");

        // --- PHASE 1: Creating "Short-Lived" Subscribers ---
        // Imagine a chat app where users join and leave quickly.
        for (int i = 0; i < 10000; i++) {
            createSubscriber(coderArmy, i);
        }

        // We have exited the loop. The 'tempSub' objects inside the loop
        // are now out of scope. We expect them to be Garbage Collected.

        System.out.println("--- Requesting Garbage Collection ---");
        System.gc(); // Suggest to Java to clean up memory

        // --- PHASE 2: The Leak Revealed ---
        // We expect 0 subscribers, because we threw them away.
        // But watch what happens when we upload a video.
        System.out.println("Uploading video...");
        coderArmy.uploadVideo("Memory Leak Explained");

        // RESULT: You will see 10,000 prints!
        // The Channel is holding 10,000 dead objects in its list.
    }

    private static void createSubscriber(SafeChannel channel, int id) {
        Subscriber tempSub = new Subscriber("User" + id, channel);
        channel.subscribe(tempSub);

        // After this method ends, 'tempSub' variable is destroyed.
        // BUT 'channel' still has a reference to the object in its ArrayList.
    }
}
