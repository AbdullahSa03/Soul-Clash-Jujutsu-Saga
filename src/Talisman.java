
public class Talisman extends DefensiveTool {

	public Talisman() {
		this.name = "Talisman of Cursed Evasion";
		this.effect = "There is a 30% chance of completely evading the enemy's next attack!";
	}

	@Override
	protected void printArt() {
		ASCIIArt.objectTalisman();
	}

}