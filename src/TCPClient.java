import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class TCPClient extends ConcreteSubject implements Runnable {

	private static TCPClient instance = null;
	String host;
	int port;
	JSONParser parser = new JSONParser();
	private Thread t;
	double distance;
	private boolean lightFlag = false;
	
	private TCPClient(String host, int port){
		this.host = host;
		this.port = port;
		this.t = new Thread(this);		
		t.start();
	}
	
	public static synchronized TCPClient getInstance() {
		if(instance == null) {//192.168.1.20/31 (at home)
			instance = new TCPClient("192.168.1.31", 2222);
		}
		return instance;
	}
	
	public Thread getThread() {
		return this.t;
	}
	
	@Override
	public void run() {
		try {
			Socket socket = new Socket(host, port); 
			InputStream input = socket.getInputStream(); 
			InputStreamReader reader = new InputStreamReader(input);

			//new reader
			BufferedReader br = new BufferedReader(reader);
			boolean chargingBack = false;
			String line = "";
			while ((line = br.readLine()) != null) {

				JSONObject jsonObject = (JSONObject)parser.parse(line);
				
				JSONObject accObject = (JSONObject) jsonObject.get("accelerometer");				
				JSONArray accValues = (JSONArray) accObject.get("value");
				JSONObject lightObject = (JSONObject) jsonObject.get("light");
				JSONObject gravityObject = (JSONObject) jsonObject.get("gravity");
				JSONArray gravValues = (JSONArray) gravityObject.get("value");
								
				throwDiscusMotion(accValues, chargingBack);
				lightProximityCheck(lightObject);
				gravityCheck(gravValues);
			}
			
		} catch (UnknownHostException ex) {
			UI.getInstance().println("Server not found: " + ex.getMessage());
		} catch (IOException ex) {
			UI.getInstance().println("I/O error: " + ex.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}
		UI.getInstance().printColor("Exiting... Please connect your phone and try again.", UI.Color.RED);
		System.exit(-1);
	}
	
	private void throwDiscusMotion(JSONArray accValues, boolean chargingBack) {
		
		double speed = (double) accValues.get(0); //x-axis
		//have phone horizontal and swing front and back
		distance = speed;
		Message m = null;
		
		if(!chargingBack && Math.abs(distance) > 5) {
			chargingBack = true;
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			distance = (double) accValues.get(0);
		}
		if(chargingBack && Math.abs(distance) > 10) {
			m = new Message(this, "discus throw", Double.toString(Math.abs(distance)));
			chargingBack = false;
			publishMessage(m);
		}		
	}
	
	private void lightProximityCheck(JSONObject lightObject) {
		
		double lightVal = (double) lightObject.get("value");
		Message m = null;
		
		if(lightVal > 100) {
			lightFlag = true;
		}
		if(lightVal < 50 && lightFlag == true) {
			lightFlag = false;
			m = new Message(this, "light sensor", "pick up");
			publishMessage(m);
		}
	}
	
	private void gravityCheck(JSONArray gravityValues) {
		
		double attackOrientation = (double) gravityValues.get(1);
		double defendOrientation = (double) gravityValues.get(0);
		Message m = null;
		
		if(Math.abs(attackOrientation) > 9) {
			m = new Message(this, "gravity sensor", "attack");
			publishMessage(m);
		}
		else if(Math.abs(defendOrientation) > 9){
			m = new Message(this, "gravity sensor", "defend");
			publishMessage(m);
		}
		
	}
}
