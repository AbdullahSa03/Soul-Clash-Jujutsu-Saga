
public class Gojo extends SpecialGradeSorcerer {

	public Gojo() {
		super();
		name = "Gojo";
	}
	
	public void domainExpansion() {
		damageMultiplier *= 2;
		ui.println(name + " has used 'Infinite Void' Domain Expansion. Their damage multiplier has been multiplied by 2! (It is now " + damageMultiplier + ")"); 
		usedDomainExpansion = true;
		ASCIIArt.infiniteVoid();
		BackgroundMusicPlayer.getInstance().stop();
		BackgroundMusicPlayer.getInstance().setSong("gojo.wav");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
