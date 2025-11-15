
public class CursedFinger implements GameObject {

	private String name = "Cursed Finger";
	private Character owner;
	
	public CursedFinger(Character owner) {
		this.owner = owner;
	}
	
	public Character getOwner() {
		return owner;
	}

	public void setOwner(Character owner) {
		this.owner = owner;
	}

	@Override
	public void use() {
		//Let Sukuna use the available CursedFingers once every 10 seconds during the fight
		//the object gives Sukuna 5 more energy
		owner.addEnergy(10);
	}

	@Override
	public String get_name() {
		
		return name;
	}
}
