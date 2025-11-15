import java.util.Random;

public abstract class Character implements Technique {

	double damageMultiplier = 1;
	String title;
	String name;
	double energy;
	UI ui = UI.getInstance();
	Inventory inventory = new Inventory();
	boolean isShielded = false;
	boolean isEvading = false;
	Random rand = new Random();
	private ActionStrategy strategy = new AttackStrategy();
	
	public abstract void addEnergy(double energy);
	public synchronized double getEnergy() {
		return energy;
	}
	public String getName() {
		return name;
	}
	public void capEnergy() {
		if(energy > 100) {
			energy = 100;
		}
	}
	public String getTitle() {
		return title;
	}
	public boolean isAlive() {
		return (energy > 0);
	}
	public void setInventory(Inventory i) {
		this.inventory = i;
	}
	public Inventory getInventory() {
		return inventory;
	}
	
	public void setStrategy(ActionStrategy strategy) {
		this.strategy = strategy;
	}
	
	public void useStrategy(Character receiver) {
		this.strategy.performStrategy(this, receiver);
	}
	
	public void attack(Weapon w, Character receiver) {
		w.use();
		double damage = w.getDamage();
		receiver.getDamaged(damage * damageMultiplier);
		this.useEnergy(2);
	}
	public synchronized void getDamaged(double damage) {
		
		int r = rand.nextInt(1, 11);
		if (isEvading && r <= 3) {
			ui.println(name + " has successfully evaded the attack using the Talisman of Cursed Evasion!");
		}	
		else {
			if (isEvading) {
				ui.println("Unfortunately, " + name + " couldn't evade the attack using the Talisman of Cursed Evasion in time...");
			}
			else if(isShielded) {
				damage *= 0.6;
				ui.println(name + "'s shield has blocked 40% of the attack's damage!");
			}
			energy -= damage;
			if (energy <= 0) {
				energy = 0;
				ui.println(name + " has died...");
			}
			ui.println(name + " received " + String.format("%.2f", damage) + " damage. Their energy is now: " + String.format("%.2f", energy));
		}
	}
	
	@Override
	public synchronized double useEnergy(double energy) {
		this.energy -= energy;
		ui.println(String.format("%.2f", energy) + " energy was used by " + name);
		return this.energy;
	}
}
