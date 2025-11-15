import java.util.ArrayList;

public class SchoolMap extends Map {

    protected static final char OBJECT_MARKER = 'O';
    protected static final char MEGUMI_MARKER = 'M';
    private static final int MEGUMI_X = 40;
    private static final int MEGUMI_Y = 15;
    private ArrayList<ArrayList<Integer>> objectCoordinates;
    
    public SchoolMap(ArrayList<ArrayList<Integer>> objectCoordinates) {
    	this.objectCoordinates = objectCoordinates;
    }
    
    public int getMegumiX() {
    	return MEGUMI_X;
    }
    
    public int getMegumiY() {
    	return MEGUMI_Y;
    }
    
	@Override
	protected void initializeMap() {
		
		map = new ArrayList<ArrayList<java.lang.Character>>();
		
		ArrayList<java.lang.Character> row1 = new ArrayList<>();
	    ArrayList<java.lang.Character> row2 = new ArrayList<>();
	    ArrayList<java.lang.Character> row3 = new ArrayList<>();
	    ArrayList<java.lang.Character> row4 = new ArrayList<>();
	    ArrayList<java.lang.Character> row5 = new ArrayList<>();
	    ArrayList<java.lang.Character> row6 = new ArrayList<>();
	    ArrayList<java.lang.Character> row7 = new ArrayList<>();
	    ArrayList<java.lang.Character> row8 = new ArrayList<>();
	    ArrayList<java.lang.Character> row9 = new ArrayList<>();
	    ArrayList<java.lang.Character> row10 = new ArrayList<>();
	    ArrayList<java.lang.Character> row11 = new ArrayList<>();
	    ArrayList<java.lang.Character> row12 = new ArrayList<>();
	    ArrayList<java.lang.Character> row13 = new ArrayList<>();
	    ArrayList<java.lang.Character> row14 = new ArrayList<>();
	    ArrayList<java.lang.Character> row15 = new ArrayList<>();
	    ArrayList<java.lang.Character> row16 = new ArrayList<>();
	    ArrayList<java.lang.Character> row17 = new ArrayList<>();
	    ArrayList<java.lang.Character> row18 = new ArrayList<>();
	    ArrayList<java.lang.Character> row19 = new ArrayList<>();
	    ArrayList<java.lang.Character> row20 = new ArrayList<>();
	    ArrayList<java.lang.Character> row21 = new ArrayList<>();
	    ArrayList<java.lang.Character> row22 = new ArrayList<>();
	    ArrayList<java.lang.Character> row23 = new ArrayList<>();
	    ArrayList<java.lang.Character> row24 = new ArrayList<>();
	    ArrayList<java.lang.Character> row25 = new ArrayList<>();
        
        row1.add(' ');
        for(int i=0;i<33;i++)row1.add('_');
        for(int i=0;i<12;i++)row1.add(' ');
        for(int i=0;i<34;i++)row1.add('_');
        row1.add(' ');
        map.add(row1);
        
        row2.add('|');
        for(int i=0;i<31;i++)row2.add(' ');
        row2.add(':');row2.add(':');
        for(int i=0;i<12;i++)row2.add(' ');
        row2.add(':');row2.add(':');
        for(int i=0;i<32;i++)row2.add(' ');
        row2.add('|');
        map.add(row2);
        
        row3.add('|');
        for(int i=0;i<31;i++)row3.add(' ');
        row3.add(':');row3.add(':');
        for(int i=0;i<12;i++)row3.add(' ');
        row3.add(':');row3.add(':');
        for(int i=0;i<32;i++)row3.add(' ');
        row3.add('|');
        map.add(row3);
        
        row4.add('|');
        for(int i=0;i<5;i++)row4.add(' ');
        for(int i=0;i<26;i++)row4.add('.');
        row4.add(':');row4.add(':');
        for(int i=0;i<12;i++)row4.add(' ');
        row4.add(':');row4.add(':');
        for(int i=0;i<29;i++)row4.add('.');
        for(int i=0;i<3;i++)row4.add(' ');
        row4.add('|');
        map.add(row4);
        
        row5.add('|');
        for(int i=0;i<5;i++)row5.add(' ');
        row5.add('*');row5.add(':');
        for(int i=0;i<67;i++)row5.add(' ');
        row5.add(':');row5.add(':');
        for(int i=0;i<3;i++)row5.add(' ');
        row5.add('|');
        map.add(row5);
        
        row6.add('|');
        for(int i=0;i<5;i++)row6.add(' ');
        row6.add('*');row6.add(':');
        for(int i=0;i<67;i++)row6.add(' ');
        row6.add(':');row6.add(':');
        for(int i=0;i<3;i++)row6.add(' ');
        row6.add('|');
        map.add(row6);
        
        row7.add('|');
        for(int i=0;i<5;i++)row7.add(' ');
        row7.add('*');row7.add(':');
        for(int i=0;i<67;i++)row7.add(' ');
        row7.add(':');row7.add(':');
        for(int i=0;i<3;i++)row7.add(' ');
        row7.add('|');
        map.add(row7);
        
        row8.add('|');
        for(int i=0;i<5;i++)row8.add(' ');
        row8.add('*');row8.add(':');
        for(int i=0;i<10;i++)row8.add(' ');
        row8.add('#');
        for(int i=0;i<15;i++)row8.add('=');
        row8.add(':');row8.add(':');
        for(int i=0;i<8;i++)row8.add(' ');
        row8.add(':');row8.add(':');
        for(int i=0;i<19;i++)row8.add('=');
        row8.add(':');row8.add(':');
        for(int i=0;i<8;i++)row8.add(' ');
        row8.add(':');row8.add(':');
        for(int i=0;i<3;i++)row8.add(' ');
        row8.add('|');
        map.add(row8);
        
        row9.add('|');
        for(int i=0;i<5;i++)row9.add(' ');
        row9.add('*');row9.add(':');
        for(int i=0;i<10;i++)row9.add(' ');
        row9.add('#');
        for(int i=0;i<15;i++)row9.add(' ');
        row9.add(':');row9.add(':');
        for(int i=0;i<8;i++)row9.add(' ');
        row9.add(':');row9.add(':');
        for(int i=0;i<19;i++)row9.add(' ');
        row9.add(':');row9.add(':');
        for(int i=0;i<8;i++)row9.add(' ');
        row9.add(':');row9.add(':');
        for(int i=0;i<3;i++)row9.add(' ');
        row9.add('|');
        map.add(row9);
        
        row10.add('|');
        for(int i=0;i<5;i++)row10.add(' ');
        row10.add('*');row10.add(':');
        for(int i=0;i<10;i++)row10.add(' ');
        row10.add('#');
        for(int i=0;i<15;i++)row10.add(' ');
        row10.add(':');row10.add(':');
        for(int i=0;i<8;i++)row10.add(' ');
        row10.add(':');row10.add(':');
        for(int i=0;i<19;i++)row10.add(' ');
        row10.add(':');row10.add(':');
        for(int i=0;i<8;i++)row10.add(' ');
        row10.add(':');row10.add(':');
        for(int i=0;i<3;i++)row10.add(' ');
        row10.add('|');
        map.add(row10);
        
        row11.add('|');
        for(int i=0;i<5;i++)row11.add(' ');
        row11.add('*');row11.add(':');
        for(int i=0;i<10;i++)row11.add(' ');
        row11.add('#');row11.add(' ');row11.add(' ');row11.add(':');
        for(int i=0;i<12;i++)row11.add('=');
        row11.add(':');row11.add(':');
        for(int i=0;i<8;i++)row11.add(' ');
        row11.add(':');row11.add(':');
        for(int i=0;i<19;i++)row11.add(' ');
        row11.add(':');row11.add(':');
        for(int i=0;i<8;i++)row11.add(' ');
        row11.add(':');row11.add(':');
        for(int i=0;i<3;i++)row11.add(' ');
        row11.add('|');
        map.add(row11);
        
        row12.add('|');
        for(int i=0;i<5;i++)row12.add(' ');
        row12.add('*');row12.add(':');
        for(int i=0;i<10;i++)row12.add(' ');
        row12.add('#');row12.add(' ');row12.add(' ');row12.add(':');row12.add(':');
        for(int i=0;i<11;i++)row12.add(' ');
        row12.add(':');row12.add(':');
        for(int i=0;i<8;i++)row12.add(' ');
        row12.add(':');row12.add(':');
        for(int i=0;i<19;i++)row12.add(' ');
        row12.add(':');row12.add(':');
        for(int i=0;i<8;i++)row12.add(' ');
        row12.add(':');row12.add(':');
        for(int i=0;i<3;i++)row12.add(' ');
        row12.add('|');
        map.add(row12);
        
        row13.add('|');
        for(int i=0;i<5;i++)row13.add(' ');
        row13.add('*');row13.add(':');
        for(int i=0;i<10;i++)row13.add(' ');
        row13.add('#');row13.add(' ');row13.add(' ');row13.add(':');row13.add(':');
        for(int i=0;i<11;i++)row13.add(' ');
        row13.add(':');row13.add(':');
        for(int i=0;i<8;i++)row13.add(' ');
        row13.add(':');row13.add(':');
        for(int i=0;i<19;i++)row13.add(' ');
        row13.add(':');row13.add(':');
        for(int i=0;i<8;i++)row13.add(' ');
        row13.add(':');row13.add(':');
        for(int i=0;i<3;i++)row13.add(' ');
        row13.add('|');
        map.add(row13);
        
        row14.add('|');
        for(int i=0;i<5;i++)row14.add(' ');
        row14.add('*');row14.add(':');
        for(int i=0;i<10;i++)row14.add(' ');
        row14.add('#');row14.add(' ');row14.add(' ');row14.add(':');row14.add(':');
        for(int i=0;i<11;i++)row14.add(' ');
        row14.add(':');row14.add(':');
        for(int i=0;i<8;i++)row14.add(' ');
        row14.add(':');row14.add(':');
        for(int i=0;i<19;i++)row14.add(' ');
        row14.add(':');row14.add(':');
        for(int i=0;i<8;i++)row14.add(' ');
        row14.add(':');row14.add(':');
        for(int i=0;i<3;i++)row14.add(' ');
        row14.add('|');
        map.add(row14);
        
        row15.add('|');
        for(int i=0;i<5;i++)row15.add(' ');
        for(int i=0;i<6;i++)row15.add('*');
        row15.add(':');row15.add(':');
        for(int i=0;i<4;i++)row15.add(' ');
        row15.add('#');row15.add(' ');row15.add(' ');row15.add(':');row15.add(':');
        for(int i=0;i<11;i++)row15.add(' ');
        row15.add(':');row15.add(':');
        for(int i=0;i<8;i++)row15.add(' ');
        row15.add(':');row15.add(':');
        for(int i=0;i<19;i++)row15.add('=');
        row15.add(':');row15.add(':');
        for(int i=0;i<8;i++)row15.add(' ');
        row15.add(':');row15.add(':');
        for(int i=0;i<3;i++)row15.add(' ');
        row15.add('|');
        map.add(row15);
        
        row16.add('|');
        for(int i=0;i<11;i++)row16.add(' ');
        row16.add(':');row16.add(':');
        for(int i=0;i<4;i++)row16.add(' ');
        row16.add('#');row16.add(' ');row16.add(' ');row16.add(':');row16.add(':');
        for(int i=0;i<7;i++)row16.add('=');
        row16.add(':');row16.add(':');row16.add(' ');row16.add(' ');row16.add(':');row16.add(':');
        for(int i=0;i<29;i++)row16.add(' ');
        row16.add(':');row16.add(':');
        for(int i=0;i<8;i++)row16.add(' ');
        row16.add(':');row16.add(':');
        for(int i=0;i<3;i++)row16.add(' ');
        row16.add('|');
        map.add(row16);
        
        row17.add('|');
        for(int i=0;i<11;i++)row17.add(' ');
        row17.add(':');row17.add(':');
        for(int i=0;i<4;i++)row17.add(' ');
        row17.add('#');
        for(int i=0;i<11;i++)row17.add(' ');
        row17.add(':');row17.add(':');row17.add(' ');row17.add(' ');row17.add(':');row17.add(':');
        for(int i=0;i<8;i++)row17.add(' ');
        row17.add(':');row17.add(':');
        for(int i=0;i<19;i++)row17.add('=');
        row17.add(':');row17.add(':');
        for(int i=0;i<8;i++)row17.add(' ');
        row17.add(':');row17.add(':');
        for(int i=0;i<3;i++)row17.add(' ');
        row17.add('|');
        map.add(row17);
        
        row18.add('|');
        for(int i=0;i<11;i++)row18.add(' ');
        row18.add(':');row18.add(':');
        for(int i=0;i<4;i++)row18.add(' ');
        row18.add('#');
        for(int i=0;i<11;i++)row18.add(' ');
        row18.add(':');row18.add(':');row18.add(' ');row18.add(' ');row18.add(':');row18.add(':');
        for(int i=0;i<8;i++)row18.add(' ');
        row18.add(':');row18.add(':');
        for(int i=0;i<19;i++)row18.add(' ');
        row18.add(':');row18.add(':');
        for(int i=0;i<8;i++)row18.add(' ');
        row18.add(':');row18.add(':');
        for(int i=0;i<3;i++)row18.add(' ');
        row18.add('|');
        map.add(row18);
        
        row19.add('|');
        for(int i=0;i<11;i++)row19.add(' ');
        row19.add(':');row19.add(':');
        for(int i=0;i<4;i++)row19.add(' ');
        row19.add('#');
        for(int i=0;i<11;i++)row19.add(' ');
        row19.add(':');row19.add(':');row19.add(' ');row19.add(' ');row19.add(':');row19.add(':');
        for(int i=0;i<8;i++)row19.add(' ');
        row19.add(':');row19.add(':');
        for(int i=0;i<19;i++)row19.add(' ');
        row19.add(':');row19.add(':');
        for(int i=0;i<8;i++)row19.add(' ');
        row19.add(':');row19.add(':');
        for(int i=0;i<3;i++)row19.add(' ');
        row19.add('|');
        map.add(row19);
        
        row20.add('|');
        for(int i=0;i<11;i++)row20.add(' ');
        row20.add(':');row20.add(':');
        for(int i=0;i<4;i++)row20.add(' ');
        row20.add('#');
        for(int i=0;i<11;i++)row20.add(' ');
        row20.add(':');row20.add(':');row20.add(' ');row20.add(' ');row20.add(':');row20.add(':');
        for(int i=0;i<8;i++)row20.add(' ');
        row20.add(':');row20.add(':');
        for(int i=0;i<19;i++)row20.add('=');
        row20.add(':');row20.add(':');
        for(int i=0;i<8;i++)row20.add(' ');
        row20.add(':');row20.add(':');
        for(int i=0;i<3;i++)row20.add(' ');
        row20.add('|');
        map.add(row20);
        
        row21.add('|');
        for(int i=0;i<11;i++)row21.add(' ');
        row21.add(':');row21.add(':');
        for(int i=0;i<4;i++)row21.add(' ');
        row21.add('#');
        for(int i=0;i<11;i++)row21.add(' ');
        row21.add(':');row21.add(':');row21.add(' ');row21.add(' ');row21.add(':');row21.add(':');
        for(int i=0;i<8;i++)row21.add(' ');
        row21.add(':');row21.add(':');
        for(int i=0;i<29;i++)row21.add(' ');
        row21.add(':');row21.add(':');
        for(int i=0;i<3;i++)row21.add(' ');
        row21.add('|');
        map.add(row21);
        
        row22.add('|');
        for(int i=0;i<11;i++)row22.add(' ');
        row22.add(':');row22.add(':');
        for(int i=0;i<4;i++)row22.add(' ');
        row22.add('#');
        for(int i=0;i<7;i++)row22.add('=');
        row22.add(':');
        for(int i=0;i<3;i++)row22.add(' ');
        row22.add(':');row22.add(':');row22.add(' ');row22.add(' ');row22.add(':');row22.add(':');
        for(int i=0;i<29;i++)row22.add('=');
        row22.add(':');row22.add(':');
        for(int i=0;i<8;i++)row22.add(' ');
        row22.add(':');row22.add(':');
        for(int i=0;i<3;i++)row22.add(' ');
        row22.add('|');
        map.add(row22);
        
        row23.add('|');
        for(int i=0;i<11;i++)row23.add(' ');
        row23.add(':');row23.add(':');
        for(int i=0;i<12;i++)row23.add(' ');
        row23.add(':');
        for(int i=0;i<3;i++)row23.add(' ');
        row23.add(':');row23.add(':');
        for(int i=0;i<33;i++)row23.add(' ');
        row23.add(':');row23.add(':');
        for(int i=0;i<8;i++)row23.add(' ');
        row23.add(':');row23.add(':');
        for(int i=0;i<3;i++)row23.add(' ');
        row23.add('|');
        map.add(row23);
        
        row24.add('|');
        for(int i=0;i<11;i++)row24.add(' ');
        row24.add(':');row24.add(':');
        for(int i=0;i<12;i++)row24.add(' ');
        row24.add(':');
        for(int i=0;i<3;i++)row24.add(' ');
        row24.add(':');row24.add(':');
        for(int i=0;i<33;i++)row24.add(' ');
        row24.add(':');row24.add(':');
        for(int i=0;i<8;i++)row24.add(' ');
        row24.add(':');row24.add(':');
        for(int i=0;i<3;i++)row24.add(' ');
        row24.add('|');
        map.add(row24);
        
        row25.add('\'');
        for(int i=0;i<79;i++)row25.add('-');
        row25.add('\'');
        map.add(row25);
        
        map.get(MEGUMI_Y).set(MEGUMI_X, MEGUMI_MARKER);
	}
	
	@Override
	public void openMap() {

		initializeMap();
		UI.getInstance().println("SCHOOL MAP");

		//remove later, keep for testing
        for(int i = 0; i<objectCoordinates.size(); i++) {
        	map.get(objectCoordinates.get(i).get(1)).set(objectCoordinates.get(i).get(0), OBJECT_MARKER);
        }
        
        Player p = Player.getInstance();
        // Set player's location
        
        
        if(p.getX() == MEGUMI_X && p.getY() == MEGUMI_Y) {
        	map.get(p.getY()).set(MEGUMI_X - 1, PLAYER_MARKER);
		}
        else {
        	map.get(p.getY()).set(p.getX(), PLAYER_MARKER);
        }
        String hSpace = "      ";
        
        for(int i=0;i<11;i++) {
        	if(i<=1) {
        		ui.print(0);
        	}
        	ui.print(i*8 + hSpace);
        }
        ui.println("");
        // Print the map
        for(int i=0; i<map.size(); i++) {
        	for(int j = 0; j<map.get(i).size(); j++) {
        		if(map.get(i).get(j) != 'O') ui.print(map.get(i).get(j));
        		else ui.print(' ');
        	}
        	if(i%5 == 0) ui.print(" " + i);
        	ui.println("");
        }
	}

}
