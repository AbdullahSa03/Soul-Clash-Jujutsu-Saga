
public class Nunchucks extends Weapon {

	public Nunchucks() {
		this.damage = 10;
		this.name = "Nunchucks";
	}

	@Override
	protected void printArt() {
		ASCIIArt.objectNunchucks();
	}

}
