
public class MoveLeftCommand implements Command {

	private Player player = Player.getInstance();

    public void execute() {
        player.moveLeft();
    }

    public void undo() {
        player.moveRight();
    }
}
