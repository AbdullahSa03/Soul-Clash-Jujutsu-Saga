
public class Sword extends Weapon {

	public Sword() {
		this.damage = 15;
		this.name = "Sword";
	}

	@Override
	protected void printArt() {
		ASCIIArt.objectSword();
	}
}
