import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class projectille {
	
	private double x,y,vx,vy;
	
	private int largeur,degat;
	private int temps_de_vie=0;
	
	
	public projectille(double x,double y,int largeur,int degat,double vx,double vy) {
		this.x=x;
		this.y=y;
		this.largeur=largeur;
		this.degat=degat;
		this.vx=vx;
		this.vy=vy;
	}
	
	public void update(int delta) {
		if(vx!=0) {
			x+=(vx*delta/1000f);
			/*vx-=(2*vx*delta/1000f);*/
		}
		if(vy!=0) {
			y+=(vy*delta/1000f);
			/*vy-=(2*vy*delta/1000f);*/
		}
	}
	
	public void afficher(Graphics g,GameContainer GC) {
		double a = camera.getzoom();
		g.setColor(Color.green);
		g.fillOval((float)(((this.x-largeur/2-camera.getx())+(GC.getWidth()/2))*a),(float)(((this.y-largeur/2-camera.gety())+(GC.getHeight()/2))*a),(float)(largeur*a),(float)(largeur*a));
	}
	
	public int dodamage(double x, double y) {
		if(x>this.x-largeur/2&&x<this.x+largeur/2) {
			if(y>this.y-largeur/2&&y<this.y+largeur/2) {
				return degat;
			}else {
				return 0;
			}
		}else {
			return 0;
		}
	}
	
	public void temps_de_vie(int delta) {
		temps_de_vie+=delta;
	}
	
	public int getTemps_de_vie() {
		return temps_de_vie;
	}
}
