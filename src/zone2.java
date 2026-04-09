import java.util.ArrayList;

import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class zone2 {
	
	private ArrayList<wall> wall=new ArrayList<wall>();
	private ArrayList<door> door=new ArrayList<door>();
	private ArrayList<octogone> octogone=new ArrayList<octogone>();
	
	public zone2() {
				wall.add(new wall(-1600,-800,800,100));
				wall.add(new wall(-1600,0,800,100));
				wall.add(new wall(-1600,-1800,100,1000));
				wall.add(new wall(-1600,-2800,100,1000));
				wall.add(new wall(-2600,-2800,1000,100));
				wall.add(new wall(-3600,-2800,1000,100));
				wall.add(new wall(-4600,-2800,1000,100));
				wall.add(new wall(-4600,-2800,100,1000));
				wall.add(new wall(-4600,-1800,100,1000));
				wall.add(new wall(-4600,-800,100,1000));
				wall.add(new wall(-4600,200,100,1000));
				wall.add(new wall(-4600,1200,100,1000));
				wall.add(new wall(-4600,2200,1000,100));
				wall.add(new wall(-3600,2200,1000,100));
				wall.add(new wall(-2600,2200,1100,100));
				wall.add(new wall(-1600,1200,100,1000));
				wall.add(new wall(-1600,100,100,1100));
				door.add(new door(2520,-600,100,600,false));	
				octogone.add(new octogone(-3000,-600));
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
		if(octogone.size()>0) {
		for(int i=0;i<octogone.size();i++) {
			if(d1.touch(octogone.get(i).getcorps().getBall().get(0).getx(),octogone.get(i).getcorps().getBall().get(0).gety())==true) {
				octogone.get(i).getcorps().afficher_squelette(g,GC);
				for(int j=0;j<5;j++) {
				octogone.get(i).getGun()[j].afficher_pistolet(g, GC);
				octogone.get(i).getGun()[j].afficher_projectille(g, GC);
				}
				g.setColor(Color.black);
				g.fillRect(((int)octogone.get(i).getcorps().getBall().get(0).getXvisuel(GC)),((int)octogone.get(i).getcorps().getBall().get(0).getYvisuel(GC)+55),500/3,8);
				g.setColor(Color.blue);
				g.fillRect(((int)octogone.get(i).getcorps().getBall().get(0).getXvisuel(GC)),((int)octogone.get(i).getcorps().getBall().get(0).getYvisuel(GC)+55),octogone.get(i).gethp()/3,8);
				
				}
			}
		}
	}
	public void attack(int timer,character jean,int delta,GameContainer GC) {
		if(octogone.size()>0) {
		for(int i=0;i<octogone.size();i++) {
		octogone.get(i).attack(timer, jean, delta,GC);
		}
		}
	}
	
	public void Time(int delta,Gun pistolet,GameContainer GC) {
		if(octogone.size()>0) {
		for(int i=0;i<octogone.size();i++) {
		octogone.get(i).getcorps().Time(delta);
		octogone.get(i).getdegat(pistolet);
		for(int j=0;j<5;j++) {
		octogone.get(i).getGun()[j].Time(delta);
		}
		
		if(octogone.get(i).gethp()<=0) {
			octogone.remove(i);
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
	public ArrayList<octogone> getOctogone() {
		return octogone;
	}
}