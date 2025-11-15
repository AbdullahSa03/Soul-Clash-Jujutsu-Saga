
public abstract class DefensiveTool implements GameObject {

	protected String name;
	protected String effect;
	
	protected abstract void printArt();
	
	@Override
	public void use() {
		printArt();
		UI.getInstance().println(name + " has been used!\n" + effect);
	}

	@Override
	public String get_name() {
		return name;
	}

}