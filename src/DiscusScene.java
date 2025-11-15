import java.util.ArrayList;
import java.util.Collections;

public class DiscusScene extends DiscusThrow implements Scene {

	private ArrayList<Character> characters;
	
	public DiscusScene(ArrayList<Character> characters) {
		this.characters = characters;
	}
	
	@Override
	public void next(Context context) {
		context.setScene(new TransitionScene(characters));
	}

	@Override
	public void runScene() {
		
		ASCIIArt.discusScene();
		ui.println("\nYou are about to witness a fierce competition in a discus throw contest.\n"
				+ "Three powerful characters from the Jujutsu Kaisen universe are ready to showcase their skills.\n"
				+ "Who will emerge victorious and claim the coveted prize? It's up to you to find out!\n"
				+ "\n\tCharacters involved: Yuji, Megumi, Panda"
				+ "\n\tObjects involved: Discus"
				+ "\n\tLocation: Jujutsu High Playground");
		ArrayList<Double> distances = new ArrayList<Double>();
		
		for(int i=0; i < characters.size(); i++) {
			if(i == 0) {
				ui.print("\nStarting is the ");
			}
			else if(i == characters.size() - 1) {
				ui.print("\nLast is the ");
			}
			else {
				ui.print("\nNext is the ");
			}
			ui.println(characters.get(i).getTitle() + " " + characters.get(i).getName());
			discusThrow((Sorcerer) characters.get(i));
			distances.add(((Sorcerer) characters.get(i)).discusDistance);
		}
		int idxOfWinner = distances.indexOf(Collections.max(distances));

		ui.println("\n***The winner of the Annual Discus Throwing Competition is: "
				+ characters.get(idxOfWinner).getName() + " with a distance of " + String.format("%.2f", Collections.max(distances)) + " meters***\n"
						+ "They will now receive a Cursed Finger that will allow them to become stronger!!");
		
		characters.get(idxOfWinner).getInventory().add(new CursedFinger(characters.get(idxOfWinner)));
		
		ui.println("\nThe Discus Throw Scene has just ended. Make your way to the Jujutsu High School to begin the next scene...");
		
		
	}

	@Override
	protected void getReady(Sorcerer s) {
		ui.println("\t" + s.name + " is preparing for his throw."
				+ " Discus is added to inventory.");
		s.getInventory().add(new Discus(new ConcreteSubject[] {TCPClient.getInstance()})); 
	}

	@Override
	protected void addDistance(Sorcerer s) {
		
		if(s.getEnergy() >= 5.0) {
			s.useEnergy(5.0);
			Discus d = (Discus) s.getInventory().getObj(("Discus"));
			d.distance += 5 * s.getDamageMultiplier();
			ui.println("Initial distance of " + String.format("%.2f", d.distance) + " meters was added...");
		}
		else {
			ui.println("\tCannot use more energy, normal throw is used");
		}
	}

	@Override
	protected void throwDiscus(Sorcerer s) {
		
		GameObject obj = s.getInventory().getObj("Discus");
		if(obj != null) {
			ui.println("Throw your discus...");
			ASCIIArt.discusThrow();
			obj.use();
			Discus d = (Discus)obj;
			s.setDiscusDistance(d.distance);
			s.getInventory().remove(d.get_name());
		}
		else {
			ui.println(s.getName() + " does not have a discus");
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
