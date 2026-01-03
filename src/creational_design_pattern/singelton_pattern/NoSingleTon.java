package creational_design_pattern.singelton_pattern;

public class NoSingleTon {
    public NoSingleTon() {
        System.out.println("Singleton Constructor called. New Object created.");
    }

    public static void main(String[] args) {
        NoSingleTon s1 = new NoSingleTon();
        NoSingleTon s2 = new NoSingleTon();

        System.out.println(s1 == s2);
    }
}
