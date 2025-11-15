import java.util.ArrayList;

public class OpeningScene implements Scene {

	ArrayList<Character> characters;
	UI ui = UI.getInstance();
	
	public OpeningScene(ArrayList<Character> characters) {
		this.characters = characters;
	}
	
	@Override
	public void next(Context context) {
		context.setScene(new TransitionScene(characters)); 
	}

	@Override
	public void runScene() {
		ASCIIArt.gameTitle();	
		ui.println("You find yourself in the midst of an exhilarating journey inspired by the world of Jujutsu Kaisen.\r\n"
				+ "In this game, you will embark on three thrilling scenes, each offering its own unique challenges and excitement.\r\n"
				+ "Are you ready to dive into the world of Jujutsu Kaisen and experience the adventure of a lifetime? Let the games begin!\r\n"
				+ "\nInstructions:"
				+ "\n- Before each scene, you will use the Game Map to walk to the location in which the scene takes place. (The location name & coordinates will be provided)"
				+ "\n- Each scene has its own blend between text inputs and sensor inputs. (Follow instructions during that specific scene)"
				+ "\nCommands you can use:"
				+ "\n- walk up | walk down | walk left | walk right."
				+ "\n- open map | close map"
				+ "\n- undo"
				+ "\n- play/resume music | pause music | volume up | volume down"
				+ "\n- yes | no (you will be prompted with a yes or no question at some point in the game"
				+ "\n- start game | quit game (only once a scene is done, you can't quit during a scene)\n");
		
		String input;
		while(true) {	
			ui.println("\nEnter \"start game\" to start the game: ");
			input = ui.getCommand();
			if(input.equals("start game")) {
				break;
			}
			else {
				ui.println("cannot use this command now.");
			}
		}
	}

}
