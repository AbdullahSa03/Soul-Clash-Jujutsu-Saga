
public interface Subject {
	void registerObserver(Observer o);
	void deleteObserver(Observer o);
	void publishMessage(Message m);
}