
public class MoveDownCommand implements Command {

	private Player player = Player.getInstance();

    public void execute() {
        player.moveDown();
    }

    public void undo() {
        player.moveUp();
    }
}
