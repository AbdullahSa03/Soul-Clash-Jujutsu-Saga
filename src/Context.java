import java.util.ArrayList;

public class Context {

	private Scene scene;
	protected static int transition;
	protected static boolean gameEnded = false;
	protected ArrayList<Character> characters;
	
	public Context() {
		characters = new ArrayList<Character>();
		characters.add(new Yuji());
		characters.add(new Megumi());
		characters.add(new Panda());
		characters.add(new Gojo());
		characters.add(new Sukuna());
				
		this.scene = new OpeningScene(characters);
		transition = 0;
	}
	
	public void nextScene() {
		scene.next(this);
	}
	public void runScene() {
		scene.runScene();
	}
	public void setScene(Scene scene) {
		this.scene = scene;
	}

}
