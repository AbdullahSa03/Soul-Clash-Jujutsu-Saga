
public class Player {
	
    public int[] coordinates = {0, 0};
    private static Player instance;
    private Map map;

    private Player(int x, int y) {
		this.coordinates[0] = x;
		this.coordinates[1] = y;
		this.map = new GameMap();
	}
    
    private Player() {
		//does nothing
	}
    
    public static synchronized Player getInstance(int x, int y) {
    	
    	if(instance == null) {
    		instance = new Player(x,y);
    	}
    	return instance;
    }
    
    public static synchronized Player getInstance() {
    	
    	if(instance == null) {
    		instance = new Player();
    	}
    	return instance;
    }
    
    public void setMap(Map map) {
    	this.map = map;
    }
    
    public int getX() {
    	return coordinates[0];
    }
    
    public int getY() {
    	return coordinates[1];
    }
    
    public void setX(int x) {
    	coordinates[0] = x;
    }
    
    public void setY(int y) {
    	coordinates[1] = y;
    }
    
    public void openMap() {
    	//print the map
    	map.openMap();

    	try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    private boolean checkX(int z) {
    	for(int i=1;i<=8;i++) {
    		if(!java.lang.Character.isLetter(map.map.get(getY()).get(getX() + i*z)) && map.map.get(getY()).get(getX() + i*z) != ' ') {
    			return false;
    		}
    	}
    	return true;
    }
    private boolean checkY(int z) {
    	for(int i=1;i<=5;i++) {
    		if(!java.lang.Character.isLetter(map.map.get(getY() + i*z).get(getX())) && map.map.get(getY() + i*z).get(getX()) != ' ') {
    			return false;
    		}
    	}
    	return true;
    }

    public void moveRight() {
    	if(coordinates[0] <= 73) {
	    	if(checkX(1)) { 
	    		coordinates[0] += 8;
	    		UI.getInstance().println("Player moved right to (" + coordinates[0] + ", " + coordinates[1] + ")");
	    		return;
	    	}
    	}
    	UI.getInstance().println("Cannot move in that direction. Walk in another direction\n");
    }

	public void moveLeft() {
		if(coordinates[0] >= 8) {
	    	if(checkX(-1)) { 
	    		coordinates[0] -= 8;
	    		UI.getInstance().println("Player moved left to (" + coordinates[0] + ", " + coordinates[1] + ")");
	    		return;
	    	}
    	}
    	UI.getInstance().println("Cannot move in that direction. Walk in another direction\n");
    }

    public void moveUp() {
    	if(coordinates[1] >= 5) {
	    	if(checkY(-1)) { 
	    		coordinates[1] -= 5;
	    		UI.getInstance().println("Player moved up to (" + coordinates[0] + ", " + coordinates[1] + ")");
	    		return;
	    	}
    	}
    	UI.getInstance().println("Cannot move in that direction. Walk in another direction\n");
    }

    public void moveDown() {
    	if(coordinates[1] <= 20) {
	    	if(checkY(1)) { 
	    		coordinates[1] += 5;
	    		UI.getInstance().println("Player moved down to (" + coordinates[0] + ", " + coordinates[1] + ")");
	    		return;
	    	}
    	}
    	UI.getInstance().println("Cannot move in that direction. Walk in another direction\n");
    }
}
