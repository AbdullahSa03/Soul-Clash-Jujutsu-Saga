import java.util.ArrayList;

public class Inventory {

	private ArrayList<GameObject> objects;
	UI ui;

	public Inventory(){
		this.objects = new ArrayList<GameObject>();
		this.ui = UI.getInstance();
	}
	
	public void add(GameObject o) {
		objects.add(o);
		ui.println("\t\t(" + o.get_name() + " successfully added to the inventory)");
	}
	
	public void remove(String name) {
		if(getObjIdx(name) != -1) {
			objects.remove(getObjIdx(name));
			ui.println("\n\t\t" + name + " is removed from inventory");
		}
		else {
			ui.println("\n\t\t" + name + " is not found in the inventory.");
		}
	}
	
	public int getObjIdx(String name) {
		for(int i=0; i<objects.size(); i++) {
			if(objects.get(i).get_name().equals(name)) {
				return i;
			}
		}
		return -1;
	}
	
	public GameObject getObj(String name) {
		
		int idx = getObjIdx(name);
		return objects.get(idx);
	}
	
	public void useObj(int idx) {
		objects.get(idx).use();
	}	
	
	public ArrayList<GameObject> getObjects(){
		return objects;
	}
}
