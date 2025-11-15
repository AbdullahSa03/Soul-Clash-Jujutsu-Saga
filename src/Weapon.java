
public abstract class Weapon implements GameObject {

	protected double damage;
	protected String name;
	
	protected abstract void printArt();
	
	@Override
	public void use() {
		printArt();
		UI.getInstance().println(name + " was used!\n");
	}

	public double getDamage() {
		return damage;
	}

	@Override
	public String get_name() {
		return name;
	}

}
