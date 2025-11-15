
public class Shield extends DefensiveTool {

	public Shield() {
		this.name = "Shield";
		this.effect = "The shield will be used to block 40% of the enemy next attack!\n"; 
	}

	@Override
	protected void printArt() {
		ASCIIArt.objectShield();
	}	
	
}