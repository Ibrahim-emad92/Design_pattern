

public class Laze_Singleton {
    private static Laze_Singleton instance;
    private Laze_Singleton() {}
    public static Laze_Singleton getInstance() {
        synchronized (Laze_Singleton.class) {
            if (instance == null) {
                instance = new Laze_Singleton();
            }
        }
        return instance;
    } 
}