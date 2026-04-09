
import org.newdawn.slick.GameContainer;

public class character {
	//creer le personnage du joueur
	private squelette corps;
	private int hp=200;
	
	//composante du squelette du personnage
	public character(GameContainer GC) {
	corps = new squelette(GC.getWidth()/2,GC.getHeight()/2);
	corps.AddJointure(GC.getWidth()/2+60,GC.getHeight()/2+0,8,corps.getBall().get(0),1000,true);
	corps.AddJointure(GC.getWidth()/2+120,GC.getHeight()/2+0,6,corps.getBall().get(1),1000,true);
	corps.AddJointure(GC.getWidth()/2+180,GC.getHeight()/2+0,2,corps.getBall().get(2),1000,true);
	corps.AddJointure(GC.getWidth()/2+240,GC.getHeight()/2+0,1,corps.getBall().get(3),1000,true);
	corps.AddJointure(GC.getWidth()/2+80,GC.getHeight()/2+40,1,corps.getBall().get(1),1000,true);
	corps.AddJointureExterne(corps.getBall().get(0), corps.getBall().get(2), 1000,false);
	corps.AddJointureExterne(corps.getBall().get(1), corps.getBall().get(3), 1000,false);
	corps.AddJointureExterne(corps.getBall().get(2), corps.getBall().get(4), 1000,false);
	corps.AddJointureExterne(corps.getBall().get(0), corps.getBall().get(3), 1000,false);

	}
	public void getdegat(Gun pistolet) {
		for(int i = 0;i<corps.getBall().size();i++) {
			double x = corps.getBall().get(i).getx();
			double y = corps.getBall().get(i).gety();
			hp-=pistolet.dodamage(x,y);
		}
	}
	
	//recuperer le squelette du personnage
	public squelette getcorps() {
		return corps;
	}	
	
	//applique les degats pour mourrir
	public void take_damage(int x) {
		hp-=x;
	}
	
	//recupere les hp du personnages
	public int gethp() {
		return hp;
	}
}
