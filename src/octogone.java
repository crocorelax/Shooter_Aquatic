import org.newdawn.slick.GameContainer;

public class octogone {
	//un monstre qui attaque le joueur;
	private squelette corps;
	private Gun[] gun= new Gun [5];
	private int hp=4000;
	
	//creer la structure du monstre
	public octogone(int x,int y) {
		corps = new squelette(100+x,y);
		corps.AddJointure(200+x,y,8,corps.getBall().get(0),1000,true);
		corps.AddJointure(250+x,y+50,6,corps.getBall().get(1),1000,true);
		corps.AddJointure(250+x,y+150,3,corps.getBall().get(2),1000,true);
		corps.AddJointure(200+x,y+200,3,corps.getBall().get(3),1000,true);
		corps.AddJointure(100+x,y+200,3,corps.getBall().get(4),1000,true);
		corps.AddJointure(50+x,y+150,3,corps.getBall().get(5),1000,true);
		corps.AddJointure(50+x,y+50,3,corps.getBall().get(6),1000,true);
		for(int i =0;i<8;i++) {
			for(int j = 0+i;j<8;j++) {
				corps.AddJointureExterne(corps.getBall().get(i), corps.getBall().get(j), 100,true);
			}
		}
		for(int i=0;i<5;i++)
		gun[i]= new Gun(100,100,20,100,100,10000);
	
	}
	
	public void getdegat(Gun pistolet) {
		for(int i = 0;i<corps.getBall().size();i++) {
			double x = corps.getBall().get(i).getx();
			double y = corps.getBall().get(i).gety();
			hp-=pistolet.dodamage(x,y);
		}
	}
	public void attack(int timer,character jean,int delta,GameContainer GC) {
		double x = jean.getcorps().getBall().get(2).getx();
		double y = jean.getcorps().getBall().get(2).gety();
		double xvisuel = jean.getcorps().getBall().get(2).getXvisuel(GC);
		double yvisuel = jean.getcorps().getBall().get(2).getYvisuel(GC);
		double distancex = corps.getBall().get(0).getx()-x;
		double distancey = corps.getBall().get(0).gety()-y;
		double distance = corps.getBall().get(0).distance(jean.getcorps().getBall().get(2));		
		if(distance<1500) {
			for(int i=0;i<5;i++) {
			gun[i].viser(GC, corps.getBall().get(i),xvisuel,yvisuel);
			gun[i].tirer(GC,xvisuel,yvisuel);
			}
		}
		if(distance<700) {			
			corps.getBall().get(0).addVitesse((distancex/distance)*7000,(distancey/distance)*7000, delta);
		}			
		if(distance<100) {		
			corps.getBall().get(0).addVitesse((distancex/distance)*9000,(distancey/distance)*9000, delta);
			if(distance<20) {
				jean.take_damage(20);
				corps.getBall().get(0).addVitesse(-18000,-18000, delta);
				timer=0;
			}
		}
		
	}
	
	//renvoie le corps du monstre
	public squelette getcorps() {
		return corps;
	}	
	
	public Gun[] getGun() {
		return gun;
	}
	
	public void getdegat(int x) {
		hp-=x;
	}
	
	public int gethp() {
		return hp;
	}
}
