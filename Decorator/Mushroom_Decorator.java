public class Mushroom_Decorator extends Pizza_Decorator {
    public Mushroom_Decorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Mushroom";
    }
    @Override
    public double getCost() {
        return super.getCost() + 1.75;
    }
}
