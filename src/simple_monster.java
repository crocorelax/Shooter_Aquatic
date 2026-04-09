
public class simple_monster {
	//un monstre qui attaque le joueur;
	private squelette corps;
	private int hp=500;
	
	//creer la structure du monstre
	public simple_monster(int x,int y) {
	corps = new squelette(100+x,y);
	corps.AddJointure(200+x,y,8,corps.getBall().get(0),1000,true);
	corps.AddJointure(300+x,y,6,corps.getBall().get(1),1000,true);
	corps.AddJointure(400+x,y,3,corps.getBall().get(2),1000,true);
	corps.AddJointureExterne(corps.getBall().get(0), corps.getBall().get(2), 100,false);
	corps.AddJointureExterne(corps.getBall().get(1), corps.getBall().get(3), 100,false);
	
	}
	
	//renvoie le corps du monstre
	public squelette getcorps() {
		return corps;
	}	
	
	public void getdegat(Gun pistolet) {
		for(int i = 0;i<corps.getBall().size();i++) {
			double x = corps.getBall().get(i).getx();
			double y = corps.getBall().get(i).gety();
			hp-=pistolet.dodamage(x,y);
		}
	}
	
	public int gethp() {
		return hp;
	}
	
	public void attack(int timer,character jean,int delta) {
		
			double distancex = corps.getBall().get(0).getx()-jean.getcorps().getBall().get(2).getx();
			double distancey = corps.getBall().get(0).gety()-jean.getcorps().getBall().get(2).gety();
			double distance = corps.getBall().get(0).distance(jean.getcorps().getBall().get(2));			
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
}
