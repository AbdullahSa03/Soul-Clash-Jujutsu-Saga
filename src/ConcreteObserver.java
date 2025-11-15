import java.util.ArrayList;

public class ConcreteObserver implements Observer {
	
	ConcreteSubject[] subjects = null;

	public ConcreteObserver(ConcreteSubject[] subjects) {
		this.subjects = subjects;
		for(int i = 0; i < subjects.length; i++) {
			subjects[i].registerObserver(this);
		}
	}

	public ConcreteObserver(ArrayList<Character> characters) {
		
	}

	@Override
	public void update(Message m) {
		
	}
}
