import java.util.ArrayList;


import org.lwjgl.input.Mouse;
import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class Gun {
	private double x,y;
	private int damage;
	private int portée;
	private int précision;
	private int capacité;
	private int nb_proj;
	private ArrayList<projectille> Projectille=new ArrayList<projectille>();
	
	public Gun(double x,double y,int damage, int portée, int precision, int capacité) {
		this.x=x;
		this.y=y;
		this.damage=damage;
		this.portée=portée;
		this.précision=precision;
		this.capacité=capacité;
		nb_proj=capacité;
	}
	
	public void recharger() {
		nb_proj=capacité;
	}
	
	public void viser(GameContainer GC,ball main,double cible_x,double cible_y) {
		double a = camera.getzoom();
		double dx = cible_x-(((main.getx()-20-camera.getx())+(GC.getWidth()/2))*a);
		double dy = cible_y-(((main.gety()-20-camera.gety())+(GC.getHeight()/2))*a);
		double d = Math.sqrt(dx*dx+dy*dy);
		x=50*(dx/d)+main.getx();
		y=-50*(dy/d)+main.gety();
		
	}
	
	public void tirer(GameContainer GC,double cible_x,double cible_y) {
		if(nb_proj>0) {
			double a = camera.getzoom();
			double dx = cible_x-(((this.x-20-camera.getx())+(GC.getWidth()/2))*a);
			double dy = cible_y-(((this.y-20-camera.gety())+(GC.getHeight()/2))*a);
			double d = Math.sqrt(dx*dx+dy*dy);
			Projectille.add(new projectille(x,y,50,damage,500*(dx/d),500*(dy/d)));
			nb_proj-=1;
		}
	}
	
	public void afficher_pistolet(Graphics g,GameContainer GC) {
		double a = camera.getzoom();
		g.fillOval((float)(((this.x-20-camera.getx())+(GC.getWidth()/2))*a),(float)(((this.y-20-camera.gety())+(GC.getHeight()/2))*a),(float)(40*a),(float)(40*a));
	}

	public ArrayList<projectille> getProjectille() {
		return Projectille;
	}
	
	public void Time(int delta) {
		for(int i = Projectille.size()-1;i>-1;i--) {
			Projectille.get(i).update(delta);
			Projectille.get(i).temps_de_vie(delta);
			if(Projectille.get(i).getTemps_de_vie()>3000) {
				Projectille.remove(i);
			}
			
		}
	}
	
	public void afficher_projectille(Graphics g,GameContainer GC) {
		for(int i = Projectille.size()-1;i>-1;i--) {
			Projectille.get(i).afficher(g, GC);;
		}
	}
	
	public int dodamage(double x,double y) {
		int degat=0;
		for(int i = Projectille.size()-1;i>-1;i--) {
			degat+=Projectille.get(i).dodamage(x,y);
			if(Projectille.get(i).dodamage(x,y)>0)
				Projectille.remove(i);
		}
		return degat;
	}
	
	public int getCapacité() {
		return capacité;
	}
	
	public int getNb_proj() {
		return nb_proj;
	}
}
