
public class SpecialGradeCurse extends Curse {
	
	boolean usedDomainExpansion;

	public SpecialGradeCurse() {
		this.damageMultiplier = 1.5;
		this.title = "Special Grade Curse";
		usedDomainExpansion = false;
	}
	
	public void domainExpansion() {
		damageMultiplier *= 2;
		ui.println(name + " has used Domain Expansion. Their damage multiplier has been multiplied by 2! (It is now " + damageMultiplier + ")"); 
		usedDomainExpansion = true;
	}

	@Override
	public synchronized double useEnergy(double energy) {
		this.energy -= energy * 0.8;
		UI.getInstance().println(String.format("%.2f", energy * 0.8) + " energy was used");
		return this.energy;
	}
	
	@Override
	public synchronized void addEnergy(double energy) {
		this.energy += energy;
		this.capEnergy();
	}
}
