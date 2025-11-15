import java.util.Stack;

public class MovementHandler {
	
	public Command[] cmds;
	
	public MovementHandler(Command[] cmds) {
		this.cmds = cmds;
	}

	private Stack<Integer> commandHistory = new Stack<Integer>();

    public void executeCommand(int idx) {
        cmds[idx].execute();
        commandHistory.push(idx);
    }

    public void undoLastCommand() {
    	if(!commandHistory.isEmpty()) {
    		int lastCommandIdx = commandHistory.pop();
    		cmds[lastCommandIdx].undo();
    	}
    	else {
    		UI.getInstance().println("No commands to undo");
    	}
    }
}
