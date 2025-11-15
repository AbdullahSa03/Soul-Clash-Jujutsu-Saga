
public class Discus extends ConcreteObserver implements GameObject {

	double distance = 0;
	TCPClient client = TCPClient.getInstance();
	UI ui = UI.getInstance();
	private boolean isDeleted = false;
	boolean waitingThrow = false;
	
	public Discus(ConcreteSubject[] s) {
		super(s);
	}
	
	@Override
	public void use() {
		while(!isDeleted) // stay here until the client removes "this" observer
		{
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		isDeleted = false;
	}
	
	@Override
	public void update(Message m) { //read the received message
		if(m.topic.equals("discus throw") && waitingThrow) { //if the topic is discus throw
			distance += Double.parseDouble(m.payload); //use the payload from the message
			ui.println("Distance = " + String.format("%.2f", distance) + " meters");
			client.deleteObserver(this); //observer has used the message, no longer expecting a message
			isDeleted = true;
		}
	}
	
	@Override
	public String get_name() {
		return "Discus";
	}

}
