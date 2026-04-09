import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class wall {
    private int x;
    private int y;
    private int largeur;
    private int longe;

    public wall(int x,int y, int larg, int longe){
        this.x=x;
        this.y=y;
        this.largeur=larg;
        this.longe=longe;
    }
    public void afficher(Graphics g,GameContainer GC) {
    	float a = (float)camera.getzoom();
        g.fillRect((float)((x-camera.getx()+GC.getWidth()/2)),(float)((y-camera.gety()+GC.getHeight()/2)),largeur*a,longe*a);

    }
    public boolean coll(float xx, float yy ) {
        if (x<xx+5&&x+largeur>xx+5&&y<yy+5&&y+longe>yy+5)
        return true;
        return false;

    }
    
    public int getx() {
    	return x;
    }
    public int gety() {
    	return y;
    }


}