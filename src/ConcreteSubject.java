import java.util.ArrayList;

public class ConcreteSubject implements Subject {
	ArrayList<Observer> observers;
	
	public ConcreteSubject(){
		observers = new ArrayList <Observer>();
	}
	
	@Override
	public void registerObserver(Observer o) {
		observers.add(o);
	}

	@Override
	public void deleteObserver(Observer o) {
		observers.remove(o);
	}

	@Override
	public void publishMessage(Message m) {
		 for (int i = 0; i < observers.size(); i++) {
			 Observer observer = (Observer)observers.get(i);
			 observer.update(m);
		 }
	}
}
