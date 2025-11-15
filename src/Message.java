public class Message {
	Object origin;
	String topic;
	String payload; //String to make it a generic message used by any subject
	
	Message(Object origin, String topic, String payload){
		this.origin = origin;
		this.topic = topic;
		this.payload = payload;
	}
	
	public String toString() {
		return "origin: " + origin +
				"\ntopic: " + topic +
				"\npayload: " + payload;
	}
}