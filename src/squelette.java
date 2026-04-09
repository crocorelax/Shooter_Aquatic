import java.util.ArrayList;

import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class squelette {
	//composer de jointure relier par des bones avec un nombre inconnu de jointure et de bones donc array,
	//sera utiliser par toutes les creatures que l'on creer personnage comme monstre.
	private ArrayList<ball> ball=new ArrayList<ball>();
	
	private ArrayList<bones> Bones=new ArrayList<bones>();
	
	//créer un squelette = une simple jointure
	public squelette(double x,double y) {
		ball.add(new ball(x,y));
	}
	
	//ajouter une jointure donc un os avec puisque tout est relié a la fin
	public void AddJointure(double x,double y,double z,ball a,double s,boolean afficher) {
		ball.add(new ball(x,y));
		Bones.add(new bones(a,ball.get(ball.size()-1),s,afficher));
		
	}
	
	//ajouter des jointure invisible afin d'eviter de passer  a travers son propre corps
	public void AddJointureExterne(ball a,ball b,double s,boolean afficher) {
		Bones.add(new bones(a,b,s,afficher));
	}
	
	
	
	
	public ArrayList<ball> getBall() {
		return ball;
	}
	public ArrayList<bones> getBones() {
		return Bones;
	}
	

	//appliquer les mises a jour des bones et des jointure(unie les deux commandes en une seule)
	public void Time(int delta) {
		for(int i=0;i<ball.size();i++) {
			if(ball.get(i)!=null) {
				if(ball.get(i)!=null) {
					ball.get(i).update(delta);
				}
			}
		}
		for(int i=0;i<Bones.size();i++) {
			if(Bones.get(i)!=null) {
				if(Bones.get(i)!=null) {
					Bones.get(i).liaisons(delta);
				}
			}
		}
	}

	//afficher les jointures et les bones(unie les deux commandes en une seule)
	public void afficher_squelette(Graphics g,GameContainer GC) {
		for(int i=0;i<ball.size();i++) {
			if(ball.get(i)!=null) {
				ball.get(i).afficher_jointure(g, GC);
				}
		}
		for(int i=0;i<Bones.size();i++) {
			if(Bones.get(i)!=null) {
			Bones.get(i).afficher_bones(g,GC);
			}
		}
	}
	
	//acceleration en gros(simplifie pour fichier waterworld)
	public void ajouter_vitesse(int i,double vx, double vy,int delta) {
		ball.get(i).addVitesse(vx, vy, delta);
	}

}
