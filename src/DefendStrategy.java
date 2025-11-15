import java.util.Random;

public class DefendStrategy implements ActionStrategy {

	private Random r = new Random();
	
	public void performStrategy(Character owner, Character receiver) {
		
		boolean item = r.nextBoolean();
		GameObject i = null;
		if(item) {
			i = owner.getInventory().getObj("Shield");
			owner.isShielded = true;
		}
		else {
			i = owner.getInventory().getObj("Talisman of Cursed Evasion");
			owner.isEvading = true;
		}
		i.use();
	}
}