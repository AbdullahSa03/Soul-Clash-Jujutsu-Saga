import java.util.Random;

public class AttackStrategy implements ActionStrategy {

	private Random r = new Random();
	
	public void performStrategy(Character owner, Character receiver) {
		
		int weapon = r.nextInt(0,3);
		Weapon w = null;
		switch(weapon) {
		case 0:
			w = (Weapon) owner.getInventory().getObj("Sword");
			break;
		case 1:
			w = (Weapon) owner.getInventory().getObj("Nunchucks");
			break;
		case 2:
			w = (Weapon) owner.getInventory().getObj("Fists");
			break;
		}
		owner.attack(w, receiver);
	}
}