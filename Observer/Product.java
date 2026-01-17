
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public class Product implements Subject {

    private String name;
    private String availability="null";

    private List<Observer> observerList = new CopyOnWriteArrayList<>();

    public Product(String name){
        this.name=name;
    }
    
    @Override
    public void addObserver(Observer observer){
        observerList.add(observer);
    }

    @Override
    public void removeObserver(Observer observer){
        observerList.remove(observer);
    }

    @Override
    public void notifyAllObservers(){
        for (Observer observer : observerList) {
            observer.update(availability);
        }
    }

    public void setAvailablity(boolean available){
        availability = this.name+(available? " available":" Not available");
        notifyAllObservers();
    }

}
