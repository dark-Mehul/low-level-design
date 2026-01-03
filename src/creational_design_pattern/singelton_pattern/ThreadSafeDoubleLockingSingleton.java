package creational_design_pattern.singelton_pattern;

public class ThreadSafeDoubleLockingSingleton {
    // 1. VOLATILE IS MANDATORY
    // Without volatile, other threads might see a "half-initialized" object
    private static volatile ThreadSafeDoubleLockingSingleton instance = null;

    private ThreadSafeDoubleLockingSingleton() {
        System.out.println("Singleton Constructor Called!");
    }

    public static ThreadSafeDoubleLockingSingleton getInstance() {

        // First Check: No locking.
        // If instance is already created, we skip the bottleneck entirely.
        if(instance == null){

            // Only lock if we think we need to create the object
            synchronized (ThreadSafeDoubleLockingSingleton.class) {// Lock for thread safety

                // CRITICAL SECTION RE-CHECK (The "Double Check")
                // We must check again because another thread might have
                // created the instance while we were waiting for the lock.
                if (instance == null) {
                    instance = new ThreadSafeDoubleLockingSingleton();
                }
            }
        }
                return instance;

    }

    public static void main(String[] args) {
        ThreadSafeDoubleLockingSingleton s1 = ThreadSafeDoubleLockingSingleton.getInstance();
        ThreadSafeDoubleLockingSingleton s2 = ThreadSafeDoubleLockingSingleton.getInstance();

        System.out.println(s1 == s2);
    }
}
