
public abstract class DiscusThrow {

	UI ui = UI.getInstance();
	
	final void discusThrow(Sorcerer s) { 
		getReady(s);
		enterField(s);
		if(useExtraEnergy(s)) {
			addDistance(s);
		}
		((Discus) s.getInventory().getObj("Discus")).waitingThrow = true;
		throwDiscus(s);
	}
	abstract void getReady(Sorcerer s); //"name" + is preparing for his throw, add discus to inventory
	protected void enterField(Sorcerer s) {
		ui.println("\t" + s.getName() + " is entering the field...");
	}
	protected boolean useExtraEnergy(Sorcerer s) { //user decide whether extra energy is used
		ui.print("\tDo you want " + s.getName() + " to use extra energy? ");
		String string = ui.getCommand();
		if(string.equalsIgnoreCase("yes")) {
			return true;
		}
		return false;		
	}
	abstract void addDistance(Sorcerer s); //distance += 5 meters, energy -= 5
	abstract void throwDiscus(Sorcerer s); //use JSON object, measure speed, speed = distance
}