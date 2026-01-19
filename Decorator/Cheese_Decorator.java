public class Cheese_Decorator extends Pizza_Decorator {
    public Cheese_Decorator(Pizza pizza) {
        super(pizza);
    }
    @Override
    public String getDescription() {
        return super.getDescription() + ", Cheese";
    }
    @Override
    public double getCost() {
        return super.getCost() + 2.00;
    }
}
