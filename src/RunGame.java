
public class RunGame{
	
	public RunGame() {
		this.runGame();
	}

	private void runGame() {
		
		Player.getInstance(40,0);
		
		Context scene = new Context();
		
		while(true) {
			scene.runScene();
			scene.nextScene();
		}
	}
}
