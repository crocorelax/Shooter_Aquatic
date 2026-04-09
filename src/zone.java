

import java.util.ArrayList;

import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class zone {
	
	private ArrayList<wall> wall=new ArrayList<wall>();
	private ArrayList<door> door=new ArrayList<door>();
	private ArrayList<simple_monster> simple_monster=new ArrayList<simple_monster>();
	
	public zone() {
				wall.add(new wall(1920/3,0,800,100));
		        wall.add(new wall(0,1070,2020,100));
		        wall.add(new wall(0,0,100,1080));
		        wall.add(new wall(1920,0,100,1080));
		        wall.add(new wall(-800,0,800,100));
		        wall.add(new wall(-800,-800,800,100));
		        wall.add(new wall(0,-700-1080,100,1080));
		        wall.add(new wall(0,-1780-1080,100,1080));
		        wall.add(new wall(0,-2860,1920,100));
		        wall.add(new wall(1920,-2860,100,1080));
		        wall.add(new wall(1920,-1780,100,1080));
		        wall.add(new wall(1920,-700,800,100));
		        wall.add(new wall(1920,0,800,100));
		        door.add(new door(-600,-700,100,700,false));
                door.add(new door(2520,-600,100,600,false));	
		        simple_monster.add(new simple_monster(1920/2,-1700));
	}
	
	public void afficher(detection d1,Graphics g,GameContainer GC) {
		 g.setColor(Color.blue);
		for(int i=0;i<wall.size();i++) {
			 if(d1.touch(wall.get(i).getx(), wall.get(i).gety())==true) {
		            wall.get(i).afficher(g, GC);		            
		            }
		}
		for(int i=0;i<door.size();i++) {
            if(d1.touch(door.get(i).getx()+400, door.get(i).gety()+100)==true) {
                    door.get(i).afficher(g, GC);
        
            }
        }
		if(simple_monster.size()>0) {
		for(int i=0;i<simple_monster.size();i++) {
			if(d1.touch(simple_monster.get(i).getcorps().getBall().get(0).getx(),simple_monster.get(i).getcorps().getBall().get(0).gety())==true) {
				simple_monster.get(i).getcorps().afficher_squelette(g,GC);
				g.setColor(Color.black);
				g.fillRect(((int)simple_monster.get(i).getcorps().getBall().get(0).getXvisuel(GC)),((int)simple_monster.get(i).getcorps().getBall().get(0).getYvisuel(GC)+55),500/3,8);
				g.setColor(Color.blue);
				g.fillRect(((int)simple_monster.get(i).getcorps().getBall().get(0).getXvisuel(GC)),((int)simple_monster.get(i).getcorps().getBall().get(0).getYvisuel(GC)+55),simple_monster.get(i).gethp()/3,8);
				
				}
			}
		}
	}
	public void attack(int timer,character jean,int delta) {
		if(simple_monster.size()>0) {
			for(int i=0;i<simple_monster.size();i++) {
				simple_monster.get(i).attack(timer, jean, delta);
			}
		}
	}
	
	public void Time(int delta,Gun pistolet) {
		if(simple_monster.size()>0) {
			for(int i=0;i<simple_monster.size();i++) {
				simple_monster.get(i).getcorps().Time(delta);
				simple_monster.get(i).getdegat(pistolet);
				if(simple_monster.get(i).gethp()<=0) {
					simple_monster.remove(i);
					//r1= new octogone(1200,200);
				}
			}
		}else {
			for(int i=0;i<door.size();i++) {
				door.get(i).setouvert(true);
				}
		}
		
	}
	
	public ArrayList<wall> getwall() {
		return wall;
	}
	public ArrayList<door> getdoor() {
		return door;
	}
}
