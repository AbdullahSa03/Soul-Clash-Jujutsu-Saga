import java.util.ArrayList;

public class TransitionScene implements Scene {

	Player p = Player.getInstance();
	UI ui = UI.getInstance();
	private Command[] cmds = {new MoveUpCommand(), new MoveDownCommand(), new MoveRightCommand(), new MoveLeftCommand()};
	private MovementHandler handler = new MovementHandler(cmds);
	private ArrayList<Character> characters;
	private boolean gameEnded = Context.gameEnded;

	public TransitionScene(ArrayList<Character> characters) {
		this.characters = characters;
	}
	
	@Override
	public void next(Context context) {
				
		if(p.getX() == 16 && p.getY() == 10 && (gameEnded || Context.transition == 1)) {
			if(gameEnded) {
				characters.clear();
				characters.add(new Yuji());
				characters.add(new Megumi());
				characters.add(new Panda());
			}
			else {
				characters.remove(4);
				characters.remove(3);
			}
			ui.println("\nYou have just arrived at the Jujutsu High Playground and will now begin the Discus Throw Competition!!");
			context.setScene(new DiscusScene(characters));	
		}
		else if (p.getX() == 40 && p.getY() == 15 && (gameEnded || Context.transition == 2)) {
			if(gameEnded) {
				characters.clear();
				characters.add(new Yuji());
				characters.add(new Megumi());
			}
			else {
				characters.remove(2);
			}
			ui.println("\nYou have just arrived at the Jujutsu HighSchool and will now begin the Search Game!!");
			ConcreteSubject[] s = {new Clock(), TCPClient.getInstance()};
			context.setScene(new SchoolScene(s, characters));
		}
		else if (p.getX() == 64 && p.getY() == 10 && (gameEnded || Context.transition == 3)){
			if(gameEnded) {
				characters.clear();
				characters.add(new Yuji());
				characters.add(new Gojo());
				characters.add(new Sukuna());
			}
			else {
				characters.remove(1);
				characters.add(new Gojo());
				characters.add(new Sukuna());
			}
			ui.println("\nYou have just arrived at the Jujutsu High Duel Arene and will now face Sukuna for the Ultimate Sorcerer vs. Curse Battle!!");
			context.setScene(new ArenaScene(new ConcreteSubject[] {TCPClient.getInstance()}, characters));	
		}
		
	}

	@Override
	public void runScene() {
		
		Context.transition++;
		String userInput;
		BackgroundMusicPlayer.getInstance().stop();
		BackgroundMusicPlayer.getInstance().setSong("walking.wav");
		//Chill Gaming Mix
		
		switch(Context.transition) {
	    case 1:
	        ui.println("\nYou are starting at the location: (40,0) and your player's position is indicated with the icon \'P\'\n"
	        		+ "\nPlease walk to the Jujutsu High Playground to start the scene. (walk 2 steps down and 3 steps to the left)\n");
	        break;
	    case 2:
	        ui.println("\nYou are starting at the location: (16,10) and your player's position is indicated with the icon \'P\'\n"
	        		+ "\nPlease walk to the Jujutsu High School to start the scene. (walk 3 steps right and 1 step down)\n");
	        break;
	    case 3:
	        ui.println("\nYou are starting at the location: (64,10) and your player's position is indicated with the icon \'P\'\n"
	        		+ "\nPlease walk to the Jujutsu High Duel Arena to start the scene. (walk 1 step up and 3 steps to the right)\n");
	        break;
	    default:
	        ui.println("\nCongratulations! You have completed the Jujutsu Kaisen Adventure Game..."
	                    + "\nYou can either replay a specific scene by walking to its location, or enter \"quit game\" to exit the game.\n");
	        break;
		}

		p.openMap();
		
		while(true) {	
			ui.println("\nPlease walk...");
			userInput = ui.getCommand();
			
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
	      		
	      		case "quit game":
	      			if (gameEnded) {
		      			ui.println("As the credits roll, take a moment to reflect on your journey through the world of Jujutsu Kaisen.\n"
		    					+ "Your courage, determination, and strategic thinking have guided you through challenging scenes and thrilling encounters.\n"
		    					+ "\nCredits:\n"
		    					+ "- Story: [based on the anime Jujutsu Kaisen]\n"
		    					+ "- Game Designed by: [Team Jujutsu - Mohamad Chehab | Abdullah Salmeh | Mustafa Alani | Abdulaziz Alotaibi]\n"
		    					+ "- Special Thanks to: [Prof. Omar Arif | Ali Reza]\n"
		    					+ "\nThank you for playing! We hope you enjoyed the adventure and look forward to seeing you again in future games.\n"
		    					+ "Until then, may your spirit be as resilient as Gojo's domain and as fierce as Sukuna's curse!\n"
		    					+ "\n***Quiting game***");
	      				System.exit(0);
	      			}
	      			ui.printColor("You cannot quit the game before finishing it!", UI.Color.RED);

	      		default:
	      			break;
	      		}
			
				int x = p.getX();
				int y = p.getY();
				p.openMap();
				
				if(x == 16 && y == 10) {
					if(Context.transition == 1 || gameEnded) { 
						break;
					}
					else {
						ui.println("You have already completed this scene. Go to another location to start your next scene!");
					}
				}
				else if(x == 40 && y == 15) { 
					if(Context.transition == 2 || gameEnded) { 
						break;
					}
					else {
						if(Context.transition > 2) {
							ui.println("You have already completed this scene. Go to Jujutsu High Duel Arena to start your next scene!");
						}
						else {
							ui.println("You should walk to Jujutsu High Playground and complete that scene first!");
						}
					}
				}
				else if(x == 64 && y == 10) {
					if(Context.transition == 3 || gameEnded) { 
						break;
					}
					else {
						ui.println("You should complete the scene at Jujutsu High School before starting this scene!");
					}
				}
			}
		}
	}

}
