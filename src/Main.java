import org.newdawn.slick.AppGameContainer;

import org.newdawn.slick.SlickException;

public class Main {

	public static void main(String[] args) throws SlickException{
		waterworld monJeu = new waterworld("waterworld");
		AppGameContainer app = new AppGameContainer(monJeu);
		app.setDisplayMode(1920,1080,false);
		app.setTargetFrameRate(60);
		app.setShowFPS(false);
		app.start();
		
	}
}
