package behavioral_design_pattern.Observer_design_pattern.interfaces;

// Observable interface: a YouTube channel interface
public interface IChannel {
    void subscribe(ISubscriber subscriber);
    void unsubscribe(ISubscriber subscriber);
    void notifySubscribers();

    String getVideoData();
}
