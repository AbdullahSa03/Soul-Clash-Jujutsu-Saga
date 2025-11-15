import java.util.Scanner;

public class UI implements Runnable {
	
	private Thread t;
	private static UI instance;
	private Scanner s;
	private String command;
	private boolean expectingInput;
	private boolean flag;
	
	public enum Color {

	    BLACK("\u001B[30m"),
	    RED("\u001B[31m"),
	    GREEN("\u001B[32m"),
	    YELLOW("\u001B[33m"),
	    BLUE("\u001B[34m"),
	    PURPLE("\u001B[35m"),
	    CYAN("\u001B[36m"),
	    WHITE("\u001B[37m");

	    private static final String RESET = "\u001B[0m";

	    private final String code;

	    private Color(String code) {
	        this.code = code;
	    }

	    public static String colorize(String message, Color color) {
	        return color.code + message + RESET;
	    }
	}
	
	private UI() {
		flag = false;
		expectingInput = false;
		s = new Scanner(System.in);
		t = new Thread(this);
		t.start();
	}
	
	public static synchronized UI getInstance() {
		
		if (instance == null) {
			
			instance = new UI();
		}
		return instance;
	}
	
	private String getUserInput() {
		
		print("\n> ");
        String input = s.nextLine().toLowerCase();
        println("");
        return input;		
	}

	@Override
	public void run() {

		while (t.isAlive()) {
			
			if (expectingInput) {
				String userInput = getUserInput();
				processCommand(userInput);
				if(command != null) {
					expectingInput = false;
				}
			}
		}
	}
	
	public void processCommand(String userInput) {
		
		if (userInput.toLowerCase().startsWith("walk ")) {
       		
       		String[] splittedText = userInput.split(" ");
       		
       		if (splittedText.length < 2) {
       			
       			while(splittedText.length < 2) {
       				
       				print("Please enter the direction to which you want to walk.");
       				String tmp = getUserInput();
       				
       				if (tmp.length() != 0) {
       					String newDir[] = tmp.split(" "); 
       					if(newDir.length !=0) {
       						splittedText = (splittedText[0] + " " + newDir[0]).split(" ");
       					}
       				}       				
       			}
       		}
       			
      		switch (splittedText[1].toLowerCase()) {
          		
          		case "up":   
          		case "down":   
          		case "left":    
          		case "right": 
          		case "undo":
          			command = splittedText[1].toLowerCase();
          			break;          			
          		default:
          			print("Invalid direction... Input again.");	
          			break;
          	}
       	}
		else if((userInput.toLowerCase().startsWith("yes"))) {
			command = "yes";
		}
		else if((userInput.toLowerCase().startsWith("no"))) {
			command = "no";
		}
       	else if ((userInput.toLowerCase().startsWith("open map"))){
       		
       		command = "open map";
       	}
       	else if ((userInput.toLowerCase().startsWith("close map"))){
       		
       		command = "close map";
       	}
       	else if ((userInput.toLowerCase().startsWith("undo"))) {
       		command = "undo";
       	}
       	else if ((userInput.toLowerCase().startsWith("start game"))) {
       		command = "start game";
       	}
       	else if ((userInput.toLowerCase().startsWith("quit game"))) {
       		command = "quit game";
       	}
       	else if ((userInput.toLowerCase().startsWith("pause music"))) {
       		BackgroundMusicPlayer.getInstance().pause();
       	}
       	else if ((userInput.toLowerCase().startsWith("play music")) || (userInput.toLowerCase().startsWith("resume music"))) {
       		BackgroundMusicPlayer.getInstance().resume();
       	}
       	else if ((userInput.toLowerCase().startsWith("volume up"))) {
       		BackgroundMusicPlayer.getInstance().volumeUp();
       	}
       	else if ((userInput.toLowerCase().startsWith("volume down"))) {
       		BackgroundMusicPlayer.getInstance().volumeDown();
       	}
       	else if(isInteger(userInput)) {
       		command = userInput;
       	}
       	else {
       		println("Invalid command...Enter again");
       	}		
	}	
	
	// verify valid entry of integer values
    public boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }
	
	public synchronized String getCommand() {
		
		command = null;
		expectingInput = true;
		while(this.getThread().isAlive() && command == null && !flag);
		expectingInput = false;
		flag = false;
		return command;
	}
	
	public void setFlag(boolean b) {
		flag = b;
	}
	
	public Thread getThread() {
		
		return t;
	}
	
	void print(Object o) {
		if (o != null)
		{
			System.out.print(o);
		}
	}
	void println(Object o) {
		if (o != null)
		{
			System.out.println(o);
		}
	}
	void printColor(Object o, Color c) {
		if (o != null)
		{
			String s = UI.Color.colorize(o.toString(), c);
			println(s);
		}
	}
}