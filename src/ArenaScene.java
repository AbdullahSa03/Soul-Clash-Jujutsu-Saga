import java.util.ArrayList;
import java.util.Random;

public class ArenaScene extends ConcreteObserver implements Scene, Runnable {

	private ArrayList<Character> characters;
	private Thread t;
	private volatile boolean pickedUp = false;
	private boolean startFight = false;
	private Random r = new Random();
	private int action;
	boolean waitingAction = false;
	UI ui = UI.getInstance();
	TCPClient client = TCPClient.getInstance();
	Yuji yuji;
	Gojo gojo;
	Sukuna sukuna;
		
	public ArenaScene(ConcreteSubject[] s, ArrayList<Character> characters) {
		super(s);
		this.characters = characters;
		this.t = new Thread(this);
		t.start();
	}

	@Override
	public void next(Context context) {
		Context.gameEnded = true;
		Player.getInstance().setX(40);
		Player.getInstance().setY(0);
		context.setScene(new TransitionScene(characters));
	}

	@Override
	public void runScene() {
		
		BackgroundMusicPlayer.getInstance().stop();
		BackgroundMusicPlayer.getInstance().setSong("fight.wav");
		//JJK battle sound
		ASCIIArt.arenaScene();
		yuji = (Yuji) characters.get(0);
		gojo = (Gojo) characters.get(1);
		sukuna = (Sukuna) characters.get(2);		
		
		ui.println("In this scene, you will be playing as Gojo, protecting Jujutsu High from the King of Curses, Sukuna.");
		
		if(Context.gameEnded) {
			ui.println("\nSince you are replaying this scene, how many Cursed Fingers do yoo want Sukuna to have (between 0 and 5).\n"
					+ "The more Cursed Fingers he has, the more challenging the fight will be!!");
			String numOfCursedFingers;
			
			while(true) {
				ui.println("\nEnter value: ");
				numOfCursedFingers = ui.getCommand();
				if(ui.isInteger(numOfCursedFingers)) {
					int num = Integer.parseInt(numOfCursedFingers);
					if(num >=0 && num <=5) {
						for(int i = 0; i < num; i++) {
							yuji.getInventory().add(new CursedFinger(yuji));
						}
						break;
					}
				}
				ui.println("Please enter a numeric value between 0 and 5.");
			}
		}
		
		sukuna.setInventory(yuji.getInventory());
		
		ui.println("\nSukuna takes over Yuji's body and claims all the Cursed Fingers!!!"
				+ "\nSukuna challanges Gojo for a 1 on 1 duel");
		
		ui.printColor("\nGojo is preparing for the fight. Pick up the Sheild, Talisman of Cursed Evasion, Nunchucks, and Sword. (Use proximity/light sensor)", UI.Color.BLUE);
		
		pickedUp = false;		
		//wait for light sensor
		while(Thread.currentThread().isAlive() && !pickedUp);
		
		Inventory gojoInv = gojo.getInventory();
		gojoInv.add(new Fists());
		gojoInv.add(new Sword());
		gojoInv.add(new Shield());
		gojoInv.add(new Talisman());
		gojoInv.add(new Nunchucks());
		ui.printColor("Gojo is prepared for the battle! ⚔️", UI.Color.BLUE);
		
		ui.printColor("\nSukuna prepares as well and picks up his weapons and defensive items...", UI.Color.RED);
		Inventory sukunaInv = sukuna.getInventory();
		sukunaInv.add(new Fists());
		sukunaInv.add(new Sword());
		sukunaInv.add(new Shield());
		sukunaInv.add(new Talisman());
		sukunaInv.add(new Nunchucks());
		ui.printColor("Sukuna is prepared for the battle! ⚔️", UI.Color.RED);
		
		int i = 0;
		startFight = true;
		ui.println("\n*****The fight for jujutsu honor has started!*****");
		while(gojo.isAlive() && sukuna.isAlive()) {
			
			if (!gojo.usedDomainExpansion && gojo.getEnergy() <= 25) {
				gojo.domainExpansion();
				BackgroundMusicPlayer.getInstance().stop();
				BackgroundMusicPlayer.getInstance().setSong("fight.wav");
			}
			if (!sukuna.usedDomainExpansion && sukuna.getEnergy() <= 25) {
				sukuna.domainExpansion();
				BackgroundMusicPlayer.getInstance().setSong("fight.wav");
			}
			
			if(i == 0) {//gojo code
				
				ui.printColor("\nIt is now Gojo's turn...", UI.Color.BLUE);
				
				ui.println("\nHold your phone vertically to randomly attack using one of your offensive tools, or hold it horizontally to randomly use a defensive tool!"
						+ "\nOffensive tools: Sword, Nunchucks, Fists (In order of attack strength)"
						+ "\nDefensive tools: Sheild, Talisman of Cursed Evasion\n");
				
				gojo.isShielded = false;
				gojo.isEvading = false;
				action = 0;
				waitingAction = true;
				while(Thread.currentThread().isAlive() && action == 0);
				if(action == 1) {
					gojo.setStrategy(new AttackStrategy());
				}
				else if (action == 2) {
					gojo.setStrategy(new DefendStrategy());
				}
				gojo.useStrategy(sukuna);
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				waitingAction = false;
			}
			
			else { //sukuna code
				ui.printColor("\n\nIt is now Sukuna's turn...", UI.Color.RED);
				sukuna.isShielded = false; //do the same with isEvading...
				sukuna.isEvading = false;
				int enemyAction = r.nextInt(1, 11);
				if(enemyAction > 3) {
					sukuna.setStrategy(new AttackStrategy());
				}
				else {
					sukuna.setStrategy(new DefendStrategy());
				}
				sukuna.useStrategy(gojo);
			}
			
			ui.println("\n**Set your phone on the table again so you can plan out your next attack!**");
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	
			i++;
			i %= 2;
			ui.println("\nGojo's energy is: " + String.format("%.2f", gojo.getEnergy()));
			ui.println("Sukuna's energy is: " + String.format("%.2f", sukuna.getEnergy()));
		}
		
		if(sukuna.isAlive()) {
			characters.remove(gojo);
			ui.printColor("The King of Curses Sukuna has won against the strongest Jujutsu sorcerer Gojo...\nDarkness has prevailed...", UI.Color.RED);
		}
		else if (gojo.isAlive()) {
			characters.remove(yuji);
			characters.remove(sukuna);
			ASCIIArt.nahIdWin();
			ui.printColor("Gojo has sacrificed Yuji and killed Sukuna, the King of Curses...\nThe Jujutsu sorcerers have defeated the evil curses.", UI.Color.BLUE);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		else {
			characters.clear();
			ui.printColor("Gojo has used all of his energy to defeat the King of Curses Sukuna...\nThe world of Jujutsu is saved at the cost of Gojo's life...", UI.Color.BLUE);
		}
		
		startFight = false;	
	}
	
	@Override
	public void update(Message m) { //read the received message
		
		if(m.topic.equals("gravity sensor") && waitingAction) {
			
			if(m.payload.equals("attack")) {
				action = 1;
			}
			else {
				action = 2;
			}
			waitingAction = false;
		}
		else if(m.topic.equals("light sensor")) {
			pickedUp = true;
		}
	}

	@Override
	public void run() {
	
		while(Thread.currentThread().isAlive() && !startFight);
		while(startFight && sukuna.getInventory().getObjIdx("Cursed Finger") != -1) {
			CursedFinger obj = (CursedFinger) sukuna.getInventory().getObj("Cursed Finger");
			try {
				Thread.sleep(10 * 1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			obj.setOwner(sukuna);
			obj.use();
			sukuna.getInventory().remove("Cursed Finger");
			ui.printColor("\t\tSukuna has consumed a Cursed Finger to heal 15 energy!! He has now " + String.format("%.2f", sukuna.getEnergy()) + " energy!\n", UI.Color.RED);
		}
			
	}

}
