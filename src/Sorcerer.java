
public abstract class Sorcerer extends Character {

	double discusDistance;
	
	public Sorcerer() {
		this.energy = 100;
		this.discusDistance = 0;
		this.damageMultiplier = 1.0;
	}
		
	@Override
	public synchronized void addEnergy(double energy) {
		this.energy += energy;
		this.capEnergy();
	}

	public double getDamageMultiplier() {
		return this.damageMultiplier;
	}
	
	public void updateDamageMultiplier(int value) {
		damageMultiplier *= value;
	}

	public void setDiscusDistance(double distance) {
		this.discusDistance = distance;
	}
}