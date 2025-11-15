import java.util.ArrayList;

public abstract class Map {

	protected static final int MAP_WIDTH = 81;
    protected static final int MAP_HEIGHT = 25;
    protected static final char EMPTY_SPACE = ' ';
    protected static final char WALL_X = '-';
    protected static final char WALL_Y = '|';
    protected static final char PLAYER_MARKER = 'P';
    
    protected ArrayList<ArrayList<java.lang.Character>> map;
    UI ui = UI.getInstance();
    
    protected Map() {
    	this.map = new ArrayList<ArrayList<java.lang.Character>>();
    }
    
    protected abstract void initializeMap();
    
    public void openMap() {
        // Reset the map
        initializeMap();
        
        // Set player's location
        map.get(Player.getInstance().getY()).set(Player.getInstance().getX(), PLAYER_MARKER);
      
        // Print the map
        for(int i=0; i<map.size(); i++) {
        	for(int j = 0; j<map.get(i).size(); j++) {
        		ui.print(map.get(i).get(j));
        	}
        	ui.println("");
        }
    }
}
