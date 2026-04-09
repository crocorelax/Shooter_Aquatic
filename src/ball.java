
import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;


public class ball {
		private double x,y,vx,vy;
		
		public double getx() {
			return x;
		}
		
		public double gety() {
			return y;
		}
		public double getxc() {
			return x;
		}
		
		public double getyc() {
			return y;
		}
		public double getVx() {
			return vx;
		}
		
		public double getVy() {
			return vy;
		}
		
		
		public void setx(double x) {
			this.x=x;
		}
		
		public void sety(double y) {
			this.y=y;
		}
		public void setvx(double vx) {
			this.vx=vx;
		}
		
		public void setvy(double vy) {
			this.vy=vy;
		}
		
		public ball(double x,double y) {
			this.x=x;
			this.y=y;
			this.vx=0;
			this.vy=0;
		}
		
		
		
		
		//afficher cette boule
		public void afficher_jointure(Graphics g,GameContainer GC) {
			double a = camera.getzoom();
			/*double x=((this.x-camera.getx())*a+(GC.getWidth()/2));
			double y=((this.y-camera.gety())*a+(GC.getHeight()/2));*/
			g.fillOval((float)(((this.x-20-camera.getx())+(GC.getWidth()/2))*a),(float)(((this.y-20-camera.gety())+(GC.getHeight()/2))*a),(float)(30*a),(float)(30*a));
		}
		
		// appliquer un deplacement
		public void update(int delta) {
			if(vx!=0) {
				x+=(vx*delta/1000f);
				vx-=(4*vx*delta/1000f);
			}
			if(vy!=0) {
				y+=(vy*delta/1000f);
				vy-=(4*vy*delta/1000f);
			}
		}
		
		public double futurx(int delta) {
			return x+(vx*delta/1000f);
		}
		public double futury(int delta) {
			return y+(vy*delta/1000f);
		}
		
		//verifier ditance entre deux instances
		public double distance(ball autre) {
			double dx = x - autre.getx();
			double dy = y - autre.gety();
			return Math.sqrt(dx*dx+dy*dy);
		}
		
		//acceleration en gros
		public void addVitesse(double vx,double vy,int delta) {
			this.vx-=vx*delta/1000f;
			this.vy-=vy*delta/1000f;
		}
		
		public double getXvisuel(GameContainer GC) {
			double a = camera.getzoom();
			double x=(((this.x-5-camera.getx())+(GC.getWidth()/2))*a);
			return x;
		}
		
		public double getYvisuel(GameContainer GC) {
			double a = camera.getzoom();
			double y=(((this.y-5-camera.gety())+(GC.getHeight()/2))*a);
			return y;
		}
		
}
