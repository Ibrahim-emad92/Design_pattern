
public class main {

    public static void main(String[] args) {
        Laze_Singleton instance1 = Laze_Singleton.getInstance();
        Laze_Singleton instance2 = Laze_Singleton.getInstance();
        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }

} 