
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class bones {
	//relier deux jointure obligatoirement
	
	
		private ball j1,j2;
		private double longeur;
		private double solidité;
		private boolean afficher;
		
		public bones (ball x, ball y,double s,boolean a) {
			this.j1=x;
			this.j2=y;
			this.longeur = j2.distance(j1);
			this.solidité=s;
			this.afficher=a;
		}
		
		public ball getj1() {
			return j1;
		}
		
		public ball getj2() {
			return j1;
		}
		
		
		//calculer la force de rappel entre les deux jointures qui sont reliés
		public void liaisons(int delta) {
			double ecart = j2.distance(j1)-longeur;
			if(ecart>0) {
				j2.addVitesse((ecart*solidité)*(j2.getx()-j1.getx())/longeur,(ecart*solidité)*(j2.gety()-j1.gety())/longeur,delta);
				j1.addVitesse(-(ecart*solidité)*(j2.getx()-j1.getx())/longeur,-(ecart*solidité)*(j2.gety()-j1.gety())/longeur,delta);
			}else if(ecart<0) {
				j2.addVitesse((ecart*solidité)*(j2.getx()-j1.getx())/longeur,(ecart*solidité)*(j2.gety()-j1.gety())/longeur,delta);
				j1.addVitesse((-ecart*solidité)*(j2.getx()-j1.getx())/longeur,-(ecart*solidité)*(j2.gety()-j1.gety())/longeur,delta);
			}
		}
		
		
		//afficher l'os
		public void afficher_bones(Graphics g,GameContainer GC) {
			if(afficher==true) {
				double a = camera.getzoom();
				g.drawLine((float)(j1.getXvisuel(GC)), (float)(j1.getYvisuel(GC)), (float)(j2.getXvisuel(GC)), (float)(j2.getYvisuel(GC)));
			}
		}		
	}
