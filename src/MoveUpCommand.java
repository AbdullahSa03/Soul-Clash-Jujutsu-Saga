
public class MoveUpCommand implements Command {

    private Player player = Player.getInstance();

    public void execute() {
        player.moveUp();
    }

    public void undo() {
        player.moveDown();
    }

}
