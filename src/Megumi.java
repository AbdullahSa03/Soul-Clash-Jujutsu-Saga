import java.util.ArrayList;

public class Megumi extends FirstGradeSorcerer {

	public Megumi() {
		super();
		name = "Megumi";
	}
	
	public void giveHint(int num, ArrayList<ArrayList<Integer>> objectCoordinates) { //num is the random index in objectCoordinates
		int objectX = objectCoordinates.get(num).get(0);
		int objectY = objectCoordinates.get(num).get(1);
		UI.getInstance().println("Megumi's hint: \"You can find a Cursed Object at (" + objectX + "," + objectY + ")");
	}
}