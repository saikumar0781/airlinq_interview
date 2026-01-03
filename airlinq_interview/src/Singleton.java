public class Singleton {
    private static Singleton singleton = null;
    //private static Singleton singleton = new Singleton(); we can do this also
    private Singleton() {

    }
    public static Singleton getInstance()
    {
        if(singleton == null)
        {
            singleton = new Singleton();
        }
        return singleton;
    }

    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstance();
        System.out.println(singleton1.hashCode());
        Singleton singleton2 = Singleton.getInstance();
        System.out.println(singleton2.hashCode());
    }
}
