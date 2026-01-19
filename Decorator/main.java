public class main {
    public static void main(String[] args) {
        Pizza pizza = new Cheese_Decorator(new Olives_Decorator(new Mushroom_Decorator(new Concrete_Component())));
        System.out.println(pizza.getDescription() + " costs $" + pizza.getCost());
    }

}
