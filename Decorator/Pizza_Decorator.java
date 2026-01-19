public class Pizza_Decorator implements Pizza{
    protected Pizza pizza;
    public Pizza_Decorator(Pizza pizza){
        this.pizza = pizza;
    }
    @Override
    public String getDescription(){
        return pizza.getDescription();
    }

    @Override
    public double getCost(){
        return pizza.getCost();
    }
    


}
