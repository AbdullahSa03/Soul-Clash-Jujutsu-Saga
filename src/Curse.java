
public abstract class Curse extends Character {
	
	public Curse() {
		this.energy = 50;
	}
	
	@Override
	public synchronized void addEnergy(double energy) {
		this.energy += energy/2;
		this.capEnergy();
	}
}
