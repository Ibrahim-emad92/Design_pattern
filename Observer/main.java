public class main {
    public static void main(String[] args) {
        Product phone=new Product("Oppo");

        Person ibrahim=new Person("ibrahim");
        Person mohamed=new Person("mohamed");
        Person waleed=new Person("waleed");

        phone.addObserver(ibrahim);
        phone.addObserver(mohamed);
        phone.addObserver(waleed);

        phone.setAvailablity(true);

    }
}
