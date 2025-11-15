import java.util.ArrayList;

public class GameMap extends Map {

    public GameMap() {
        map = new ArrayList<ArrayList<java.lang.Character>>();
        initializeMap();
    }

    @Override
    protected void initializeMap() {
    	map = new ArrayList<ArrayList<java.lang.Character>>();
        for (int i = 0; i < MAP_HEIGHT; i++) {
            ArrayList<java.lang.Character> row = new ArrayList<>();
            for (int j = 0; j < MAP_WIDTH; j++) {
                // Add walls at the edges
                if (i == 0 || i == MAP_HEIGHT - 1) {
                    row.add(WALL_X);
                }
                else if (j == 0 || j == MAP_WIDTH - 1){
                	row.add(WALL_Y);
                }
                else if (i == 10 && j == 16) {
                	row.add('O');
                }
                else if (i == 15 && j == 40) {
                	row.add('O');
                }
                else if (i == 10 && j == 64) {
                	row.add('O');
                }
                else if(i == 11 && j == 12)row.add('(');
                else if(i == 11 && j == 13)row.add('1');
                else if(i == 11 && j == 14)row.add('6');
                else if(i == 11 && j == 15)row.add(',');
                else if(i == 11 && j == 17)row.add('1');
                else if(i == 11 && j == 18)row.add('0');
                else if(i == 11 && j == 19)row.add(')');
                else if(i == 12 && j == 5)row.add('J');
                else if(i == 12 && j == 6)row.add('u');
                else if(i == 12 && j == 7)row.add('j');
                else if(i == 12 && j == 8)row.add('u');
                else if(i == 12 && j == 9)row.add('t');
        		else if(i == 12 && j == 10)row.add('s');
        		else if(i == 12 && j == 11)row.add('u');
        		else if(i == 12 && j == 12)row.add('-');
        		else if(i == 12 && j == 13)row.add('H');
        		else if(i == 12 && j == 14)row.add('i');
        		else if(i == 12 && j == 15)row.add('g');
        		else if(i == 12 && j == 16)row.add('h');
        		else if(i == 12 && j == 17)row.add(' ');
        		else if(i == 12 && j == 18)row.add('P');
        		else if(i == 12 && j == 19)row.add('l');
        		else if(i == 12 && j == 20)row.add('a');
        		else if(i == 12 && j == 21)row.add('y');
        		else if(i == 12 && j == 22)row.add('g');
        		else if(i == 12 && j == 23)row.add('r');
        		else if(i == 12 && j == 24)row.add('o');
        		else if(i == 12 && j == 25)row.add('u');
        		else if(i == 12 && j == 26)row.add('n');
        		else if(i == 12 && j == 27)row.add('d');
        		
        		else if(i == 16 && j == 36)row.add('(');
                else if(i == 16 && j == 37)row.add('4');
                else if(i == 16 && j == 38)row.add('0');
                else if(i == 16 && j == 39)row.add(',');
                else if(i == 16 && j == 41)row.add('1');
                else if(i == 16 && j == 42)row.add('5');
                else if(i == 16 && j == 43)row.add(')');
                else if(i == 17 && j == 31)row.add('J');
                else if(i == 17 && j == 32)row.add('u');
                else if(i == 17 && j == 33)row.add('j');
                else if(i == 17 && j == 34)row.add('u');
                else if(i == 17 && j == 35)row.add('t');
        		else if(i == 17 && j == 36)row.add('s');
        		else if(i == 17 && j == 37)row.add('u');
        		else if(i == 17 && j == 38)row.add('-');
        		else if(i == 17 && j == 39)row.add('H');
        		else if(i == 17 && j == 40)row.add('i');
        		else if(i == 17 && j == 41)row.add('g');
        		else if(i == 17 && j == 42)row.add('h');
        		else if(i == 17 && j == 43)row.add(' ');
        		else if(i == 17 && j == 44)row.add('S');
        		else if(i == 17 && j == 45)row.add('c');
        		else if(i == 17 && j == 46)row.add('h');
        		else if(i == 17 && j == 47)row.add('o');
        		else if(i == 17 && j == 48)row.add('o');
        		else if(i == 17 && j == 49)row.add('l');
                
        		else if(i == 11 && j == 60)row.add('(');
                else if(i == 11 && j == 61)row.add('6');
                else if(i == 11 && j == 62)row.add('4');
                else if(i == 11 && j == 63)row.add(',');
                else if(i == 11 && j == 65)row.add('1');
                else if(i == 11 && j == 66)row.add('0');
                else if(i == 11 && j == 67)row.add(')');
                else if(i == 12 && j == 56)row.add('J');
                else if(i == 12 && j == 57)row.add('u');
                else if(i == 12 && j == 58)row.add('j');
                else if(i == 12 && j == 59)row.add('u');
                else if(i == 12 && j == 60)row.add('t');
        		else if(i == 12 && j == 61)row.add('s');
        		else if(i == 12 && j == 62)row.add('u');
        		else if(i == 12 && j == 63)row.add('-');
        		else if(i == 12 && j == 64)row.add('H');
        		else if(i == 12 && j == 65)row.add('i');
        		else if(i == 12 && j == 66)row.add('g');
        		else if(i == 12 && j == 67)row.add('h');
        		else if(i == 12 && j == 68)row.add(' ');
        		else if(i == 12 && j == 69)row.add('A');
        		else if(i == 12 && j == 70)row.add('r');
        		else if(i == 12 && j == 71)row.add('e');
        		else if(i == 12 && j == 72)row.add('n');
        		else if(i == 12 && j == 73)row.add('a');
                
        		else {
                    row.add(EMPTY_SPACE);
                }
            }
            map.add(row);
        }
    }
}