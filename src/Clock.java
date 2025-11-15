
public class Clock extends ConcreteSubject implements Runnable {

	private Thread t;
	private int secondsPassed;
	private final int totalGameTime = 60;
	private UI ui = UI.getInstance();
	private boolean searchDone = false;
	
	public Clock() {
		this.secondsPassed = 10;
		this.t = new Thread(this);
		t.start();
	}
	
	public void setSearchDone(boolean searchDone) {
		this.searchDone = searchDone;
	}

	public int getGameTime() {
		return totalGameTime;
	}
	
	@Override
	public void run() {
		
		while(true) {
			try {
				Thread.sleep(10 * 1000); //update every 10 seconds
				if(secondsPassed <= totalGameTime) {
					publishMessage(new Message(this, "clock", Integer.toString(secondsPassed)));
				}
				if(secondsPassed == totalGameTime && !searchDone) {
					ui.setFlag(true);
					break;
				}
				secondsPassed += 10;
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
