import java.util.ArrayList;
import java.util.Random;

public class SchoolScene extends ConcreteObserver implements Scene {

	private ArrayList<Character> characters;
	private SchoolMap schoolMap;
	private Command[] cmds = {new MoveUpCommand(), new MoveDownCommand(), new MoveRightCommand(), new MoveLeftCommand()};
	private MovementHandler handler = new MovementHandler(cmds);
	private volatile int timePassed = 0;
	private int gameTime = ((Clock)subjects[0]).getGameTime();
	private volatile boolean pickedUp = false;
	TCPClient client = TCPClient.getInstance();
	UI ui = UI.getInstance();
	Player p = Player.getInstance();

	public SchoolScene(ConcreteSubject[] s, ArrayList<Character> characters) {
		super(s);
		this.characters = characters;
	}
	
	@Override
	public void next(Context context) {
		p.setX(40);
		p.setY(15);
		p.setMap(new GameMap());
		context.setScene(new TransitionScene(characters));
	}

	@Override
	public void runScene() {
		
		BackgroundMusicPlayer.getInstance().stop();
		BackgroundMusicPlayer.getInstance().setSong("search.wav");
		//Mission Impossible Theme
		ASCIIArt.schoolScene();
		ui.println("Get ready for a thrilling Search Game!\n"
				+ "\n\tCharacters involved: Yuji, Megumi\n"
				+ "\tObjects involved: Cursed Fingers\n"
				+ "\tLocation: Jujutsu High School\n"
				+ "\nYou have only " + gameTime + " seconds to explore your surroundings and collect as many Cursed Objects as you can.\n"
				+ "Keep your wits about you as you navigate through this challenge-filled environment.\n"
				+ "The more Cursed Objects you find the stronger you will become...\n"
				+ "\n*****START SEARCHING*****\n");
		
		p.setX(40);
		p.setY(0);
		int numOfObjectsCollected = 0;
		Yuji yuji = (Yuji) characters.get(0);
		Megumi megumi = (Megumi) characters.get(1);
		ArrayList<ArrayList<Integer>> objectCoordinates = new ArrayList<>(5);
		addObjects(objectCoordinates);
		schoolMap = new SchoolMap(objectCoordinates);
		p.setMap(schoolMap);
		
		//walk for 1 minute
		
		p.openMap();	
			
		int x, y, megumiX = schoolMap.getMegumiX(), megumiY = schoolMap.getMegumiY();
		
		while(objectCoordinates.size() > 0 && timePassed < gameTime) {
			
			String userInput;
			ui.println("\nPlease walk...");
			userInput = ui.getCommand();
			walk(userInput);
			
			x = p.getX();
			y = p.getY();
			p.openMap();
			if(x == megumiX && y == megumiY) {
				ui.println("You just found Megumi!");
				Random r = new Random();
				int num = r.nextInt(objectCoordinates.size());
				megumi.giveHint(num, objectCoordinates);
			}
			
			for(int i = 0; i<objectCoordinates.size(); i++) {
				if(x == objectCoordinates.get(i).get(0) && y == objectCoordinates.get(i).get(1)) {

					ASCIIArt.objectCrate();
					ui.println("A Cursed Finger has been found. Pick it up to add it to your inventory...");
					pickedUp = false;
					
					//wait for proximity sensor
					while(Thread.currentThread().isAlive() && !pickedUp && timePassed < gameTime);
					
					if(timePassed >= gameTime) {
						ui.println("\nYou couldn't pick up the object in time...");
						break;
					}
					
					numOfObjectsCollected++;
					yuji.getInventory().add(new CursedFinger(yuji));
					objectCoordinates.remove(i);
					ui.println(objectCoordinates.size() + " objects remaining for you to find & pick up\n");	
					if (objectCoordinates.size() != 0) {
						p.openMap();
					}
					break;
				}				
			}
		}
		((Clock) subjects[0]).setSearchDone(true);
		subjects[0].deleteObserver(this); //Clock removes this observer
		subjects[1].deleteObserver(this); //client removes this observer
		
		if (timePassed >= gameTime) {
			ui.printColor("\nTime's up!", UI.Color.RED);
		}
		else {
			ui.println("");
		}
		timePassed = 0;
		ui.println("***The Search Game is done.***");
		
		if(numOfObjectsCollected == 0) {
			ui.println("Unlucky, you didn't find any Cursed Objects");
		}
		else {
			ui.println("Congrats! You have found " + numOfObjectsCollected + " Cursed Objects."
					+ "\nYour Damage multiplier is now updated!!");
			yuji.updateDamageMultiplier(numOfObjectsCollected);
		}
		ui.setFlag(false);
		ui.println("Walk back to Megumi to start the next scene :)");
		objectCoordinates.clear();

		p.openMap();
		x = p.getX();
		y = p.getY();
		while(x != megumiX || y != megumiY) {

			String userInput;
			ui.println("\nPlease walk...");
			userInput = ui.getCommand();
			walk(userInput);
			p.openMap();
			x = p.getX();
			y = p.getY();
		} 
		
		ui.println("\nMegumi: \"Let's go to the school arena to test your new powers!\"\n");
	}
	
	private void walk(String userInput) {
			
		if(userInput != null) {
			switch (userInput) {
	  		
	  		case "up":
	  			handler.executeCommand(0);
	  			break;      			
	  		case "down":
	  			handler.executeCommand(1);
	  			break;      			
	  		case "right":
	  			handler.executeCommand(2);
	  			break;      			
	  		case "left":
	  			handler.executeCommand(3);
	  			break;      			
	  		case "open map":
	  			p.openMap();
	  			break;
	  		case "undo":
	  			handler.undoLastCommand();
	  			break;      			
	  		default:
	  			break;
	  		}
		}
	}

	private void addObjects(ArrayList<ArrayList<Integer>> objectCoordinates) {
		
		for (int i = 0; i < 5; i++) {
	        objectCoordinates.add(new ArrayList<>(2));
	    }
		//object 1
	    objectCoordinates.get(0).add(32);
	    objectCoordinates.get(0).add(5); 
	    //object 2
	    objectCoordinates.get(1).add(16);
	    objectCoordinates.get(1).add(10);
	    //object 3
	    objectCoordinates.get(2).add(40);
	    objectCoordinates.get(2).add(20);
	    //object 4
	    objectCoordinates.get(3).add(72);
	    objectCoordinates.get(3).add(20);
	    //object 5
	    objectCoordinates.get(4).add(56);
	    objectCoordinates.get(4).add(15);
	}
	
	@Override
	public void update(Message m) {
		if(m.topic.equals("clock")) {
			timePassed = Integer.parseInt(m.payload);
			int remainingTime = (gameTime - timePassed);
			ui.println("\n*" + timePassed + " seconds passed..." + remainingTime + " seconds remaining.*");
			if(remainingTime == 10) {
				ui.printColor("**Time almost done. HURRY UP!**", UI.Color.RED);
			}
		}
		if(m.topic.equals("light sensor")) {
			pickedUp = true;
		}
	}
	
}
