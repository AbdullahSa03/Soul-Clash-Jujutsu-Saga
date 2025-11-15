
public class Sukuna extends SpecialGradeCurse {

	public Sukuna(){
		this.name = "Sukuna";
		this.energy = 75;
	}
	
	public void domainExpansion() {
		damageMultiplier *= 2;
		ui.println(name + " has used 'Malevolent Shrine' Domain Expansion. Their damage multiplier has been multiplied by 2! (It is now " + damageMultiplier + ")"); 
		usedDomainExpansion = true;
		ASCIIArt.malevolentShrine();
		BackgroundMusicPlayer.getInstance().stop();
		BackgroundMusicPlayer.getInstance().setSong("sukuna.wav");
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
