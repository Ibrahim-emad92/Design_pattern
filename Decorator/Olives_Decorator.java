public class Olives_Decorator extends Pizza_Decorator {
    public Olives_Decorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Olives";
    }
    @Override
    public double getCost() {
        return super.getCost() + 1.50;
    }
}
