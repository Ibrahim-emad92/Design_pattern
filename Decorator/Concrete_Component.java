public class Concrete_Component implements Pizza{
    @Override
    public String getDescription(){
        return "Concrete Component Pizza";
    }

    @Override
    public double getCost(){
        return 10.00;
    }
}
