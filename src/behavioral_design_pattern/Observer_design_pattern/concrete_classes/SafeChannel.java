package behavioral_design_pattern.Observer_design_pattern.concrete_classes;

import behavioral_design_pattern.Observer_design_pattern.interfaces.IChannel;
import behavioral_design_pattern.Observer_design_pattern.interfaces.ISubscriber;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SafeChannel implements IChannel {

    private List<WeakReference<ISubscriber>> subscribers;
    private String name;
    private String latestVideo;

    public SafeChannel(String name) {
        this.name = name;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        if(!subscribers.contains(subscriber)){
            subscribers.add(new WeakReference<>(subscriber));
        }

    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        Iterator<WeakReference<ISubscriber>> it = subscribers.iterator();

        while(it.hasNext()){
            WeakReference<ISubscriber> ref = it.next();
            if(ref.get() == subscriber){
                it.remove();
                break;
            }
        }
    }

    @Override
    public void notifySubscribers() {
        Iterator<WeakReference<ISubscriber>> it = subscribers.iterator();
        while(it.hasNext()){
            WeakReference<ISubscriber> ref = it.next();
            ISubscriber subs = ref.get();
            if(subs != null){
                subs.update();
            }else{
                System.out.println("[CleanUp]: Found a dead subscriber. Removing...");
                it.remove();
            }
        }
    }


    public void uploadVideo(String title){
        latestVideo = title;
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
        notifySubscribers();
    }

    public String getVideoData(){
        return "\nCheckout our new video : " + latestVideo +"\n";
    }
}
