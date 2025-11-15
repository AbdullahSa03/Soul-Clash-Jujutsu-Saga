
public class SecondGradeSorcerer extends Sorcerer {

	public SecondGradeSorcerer() {
		this.damageMultiplier = 1.15;
		this.title = "Second Grade Sorcerer";
	}

	@Override
	public synchronized double useEnergy(double energy) {
		this.energy -= energy * 0.9;
		UI.getInstance().println(String.format("%.2f", energy * 0.9) + " energy was used");
		return this.energy;
	}

}
