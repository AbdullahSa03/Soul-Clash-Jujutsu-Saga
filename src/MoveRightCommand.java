
public class MoveRightCommand implements Command {
	 
	private Player player = Player.getInstance();

	 public void execute() {
		 player.moveRight();
	 }

	 public void undo() {
		 player.moveLeft();
	 }
}
