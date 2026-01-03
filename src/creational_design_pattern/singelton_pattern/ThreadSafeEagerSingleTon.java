package creational_design_pattern.singelton_pattern;

public class ThreadSafeEagerSingleTon {

    private static ThreadSafeEagerSingleTon instance = new ThreadSafeEagerSingleTon();

    private ThreadSafeEagerSingleTon() {
        System.out.println("constructor called and an object is instantiated");
    }

    public static ThreadSafeEagerSingleTon getInstance(){
        return instance;
    }


    public static void main(String[] args) {
        ThreadSafeEagerSingleTon s1 = ThreadSafeEagerSingleTon.getInstance();
        ThreadSafeEagerSingleTon s2 = ThreadSafeEagerSingleTon.getInstance();

        System.out.println(s1 == s2);
    }
}
