import org.newdawn.slick.Input;

import org.lwjgl.input.Mouse;
import org.newdawn.slick.BasicGame;
import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.TrueTypeFont;

public class waterworld extends BasicGame {

	public waterworld(String title) {
		super(title);
	}
	int timer = 0;
	Input inp;
	character joueur;
	Gun pistolet;
	int dx=0;
	int dy=0;
	int angle=0;
	Image cache;
	detection d1;
	zone z1;
	zone2 z2;
	boolean fullscreen;
	
	
	public void init(GameContainer GC) throws SlickException {
		inp = GC.getInput();
		joueur = new character(GC);
		pistolet = new Gun(0,0,100,100,10,20);
		cache = new Image("image/cache.png");
		d1 = new detection();
		fullscreen=false;		
		//camera.setzoom(1920/GC.getWidth());
		z1=new zone();
		z2=new zone2();
		
		
		
	}
	
	@Override
	public void render(GameContainer GC, Graphics g) throws SlickException {
		
		// le joueur est en vie.
		if (joueur.getcorps().getBall().get(0).getx()<2600){
			g.setBackground(Color.gray);
			//g.setColor(Color.green);
			//d1.range(g,GC);
			g.setColor(Color.red);
			joueur.getcorps().afficher_squelette(g,GC);
			pistolet.afficher_pistolet(g,GC);
			
			pistolet.afficher_projectille(g, GC);
			
			z1.afficher(d1, g, GC);
			z2.afficher(d1, g, GC);
			
            g.setColor(Color.green);
            g.fillRect(100, 100, joueur.gethp(), 40);
            g.setColor(Color.black);
            g.setLineWidth(12);
            g.drawRect(100, 100, 200, 40);


            

	        g.rotate(GC.getWidth()/2, GC.getHeight()/2,90+angle);

	        g.drawImage(cache, -1250+GC.getWidth()/2, -1250+GC.getHeight()/2);
	        
	        g.rotate(GC.getWidth()/2, GC.getHeight()/2,-(90+angle));
	        
	        g.setColor(Color.blue);
			g.fillRect(100, 100, joueur.gethp(), 40);
			/*TrueTypeFont font;
			String txt = (pistolet.getNb_proj()+"/"+pistolet.getCapacité()); 
			font = new TrueTypeFont(new java.awt.Font("Glossy Sheen Shine",java.awt.Font.PLAIN , 30), false);
			g.setFont(font);
			g.drawString(txt,100 ,200 );*/
			
		// le joueur est mort.
		}else if(joueur==null){
			TrueTypeFont font;
			String txt = "Press R for restart !"; 
			font = new TrueTypeFont(new java.awt.Font("Glossy Sheen Shine",java.awt.Font.PLAIN , 50), false);
			g.setFont(font);
			g.setColor(Color.red);
			g.drawString(txt, GC.getWidth()/2-220, GC.getHeight()/2-50); 
		}else if(joueur.getcorps().getBall().get(0).getx()>=2600) {
			TrueTypeFont font;
			String txt = "you win! Press R for to play once again !"; 
			font = new TrueTypeFont(new java.awt.Font("Glossy Sheen Shine",java.awt.Font.PLAIN , 50), false);
			g.setFont(font);
			g.setColor(Color.green);
			g.drawString(txt, GC.getWidth()/2-420, GC.getHeight()/2-50); 
			
		}
	}
	
	@Override
	public void update(GameContainer GC, int delta) throws SlickException {
		dx=(Mouse.getX()-GC.getWidth()/2);
        dy=(Mouse.getY()-GC.getHeight()/2);
        angle = (int)Math.toDegrees((Math.acos(dx/Math.sqrt(dx*dx+dy*dy))));
           if(Mouse.getY()>GC.getHeight()/2) {
           angle = -angle;
           }
		// le joueur est en vie.
		if (joueur!=null&&joueur.getcorps().getBall().get(0).getx()<2600){
			timer+=delta;
		 
			
			
		
			if(timer >30) {
			z1.attack(delta, joueur, delta);
			z2.attack(delta, joueur, delta,GC);
			timer=0;
			}
		
			
			
			
			if (GC.getInput().isKeyDown(Input.KEY_F11)) {
	            fullscreen = !fullscreen;
	            GC.setFullscreen(fullscreen);
	            System.out.println("Fullscreen: " + fullscreen);
	        }
			
			if (GC.getInput().isKeyDown(Input.KEY_ESCAPE)) 
	            GC.exit();
	        
			
			//deplacement
			if(inp.isKeyDown(inp.KEY_D)) {
				joueur.getcorps().ajouter_vitesse(0,-8000, 0, delta);
			}
			if(inp.isKeyDown(inp.KEY_Q)) {
				joueur.getcorps().ajouter_vitesse(0,8000, 0, delta);
			}
			if(inp.isKeyDown(inp.KEY_Z)) {
				joueur.getcorps().ajouter_vitesse(0,0, 8000, delta);
			}
			if(inp.isKeyDown(inp.KEY_S)) {
				joueur.getcorps().ajouter_vitesse(0,0, -8000, delta);
			}
			for(int i = 0;i<z1.getwall().size();i++) {
				for(int j = 0;j<joueur.getcorps().getBall().size();j++) {
				if(z1.getwall().get(i).coll((float)joueur.getcorps().getBall().get(j).futurx(delta),(float)joueur.getcorps().getBall().get(j).futury(delta))) {
					joueur.getcorps().getBall().get(j).setvx(0);
					joueur.getcorps().getBall().get(j).setvy(0);
				}
				}
			}
			for(int i = 0;i<z2.getwall().size();i++) {
				for(int j = 0;j<joueur.getcorps().getBall().size();j++) {
				if(z2.getwall().get(i).coll((float)joueur.getcorps().getBall().get(j).futurx(delta),(float)joueur.getcorps().getBall().get(j).futury(delta))) {
					joueur.getcorps().getBall().get(j).setvx(0);
					joueur.getcorps().getBall().get(j).setvy(0);
				}
				}
			}
			for(int i = 0;i<z1.getdoor().size();i++) {
				for(int j = 0;j<joueur.getcorps().getBall().size();j++) {
				if(z1.getdoor().get(i).coll((float)joueur.getcorps().getBall().get(j).futurx(delta),(float)joueur.getcorps().getBall().get(j).futury(delta))) {
					joueur.getcorps().getBall().get(j).setvx(0);
					joueur.getcorps().getBall().get(j).setvy(0);
				}
				}
			}
			for(int i = 0;i<z2.getdoor().size();i++) {
				for(int j = 0;j<joueur.getcorps().getBall().size();j++) {
				if(z2.getdoor().get(i).coll((float)joueur.getcorps().getBall().get(j).futurx(delta),(float)joueur.getcorps().getBall().get(j).futury(delta))) {
					joueur.getcorps().getBall().get(j).setvx(0);
					joueur.getcorps().getBall().get(j).setvy(0);
				}
				}
			}
			/*if(inp.isKeyPressed(inp.KEY_1)) {
				camera.zoom();
				
			}
			if(inp.isKeyPressed(inp.KEY_2)) {
				camera.dezoom();
			}*/
			
			if(inp.isKeyPressed(inp.KEY_E)) {
				pistolet.recharger();
			}
			
			
			
			//viser
			pistolet.viser(GC,joueur.getcorps().getBall().get(0),Mouse.getX(),Mouse.getY());
			if(inp.isMousePressed(0)) {
				pistolet.tirer(GC,Mouse.getX(),-Mouse.getY()+1080);
			}
			
				
			
			
			
			
			//camera sur joueur
			camera.setx(joueur.getcorps().getBall().get(0).getx()*camera.getzoom());
			camera.sety(joueur.getcorps().getBall().get(0).gety()*camera.getzoom());
			
			d1.deplacer(joueur.getcorps().getBall().get(0).getx(), joueur.getcorps().getBall().get(0).gety());
			
				
			
			
			//mise a jour des positions de tout le monde + calcule des force de rappel.
			
			joueur.getcorps().Time(delta);
			if(z2.getOctogone().size()>0) {
			for(int i=0;i<5;i++)
			joueur.getdegat(z2.getOctogone().get(0).getGun()[i]);
			}
			z1.Time(delta,pistolet);
			z2.Time(delta, pistolet,GC);
			pistolet.Time(delta);
			
			
			//somme nous mort ?
			if(joueur.gethp()<=0) {
				joueur=null;
			}
			
			
			//le joueur est mort.
		}else if(joueur==null){
			if(inp.isKeyDown(inp.KEY_R)) {
				joueur = new character(GC);
				//z1= new zone();
				z2=new zone2();
				camera.reset();
			}
		}else if(joueur.getcorps().getBall().get(0).getx()>2600) {
			if(inp.isKeyDown(inp.KEY_R)) {
				joueur = new character(GC);
				//z1= new zone();
				z2=new zone2();
				camera.reset();
			}
		}
	}
}
