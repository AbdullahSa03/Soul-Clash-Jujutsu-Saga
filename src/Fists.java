
public class Fists extends Weapon {

	public Fists() {
		this.damage = 5;
		this.name = "Fists";
	}
	
	@Override
	protected void printArt() {
		ASCIIArt.objectFists();
	}
	
}
