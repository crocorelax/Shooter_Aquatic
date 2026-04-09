import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class door {
    private int x;
    private int y;
    private int larg;
    private int longe;
    private boolean ouvert;

    public door(int x,int y, int larg, int longe,boolean ouvert){
        this.x=x;
        this.y=y;
        this.larg=larg;
        this.longe=longe;
        this.ouvert=ouvert;
    }
    public void afficher(Graphics g,GameContainer GC) {
        float a = (float)camera.getzoom();
        if(ouvert==true)
        	g.setColor(Color.red);
        else
        	g.setColor(Color.blue);
        g.drawRect((float)((x-camera.getx()+GC.getWidth()/2)),(float)((y-camera.gety()+GC.getHeight()/2)),larg*a,longe*a);

    }

    public int getx() {
        return x;
    }
    public int gety() {
        return y;
    }
    
    public void setouvert(boolean ouvert) {
    	this.ouvert=ouvert;
    }


    public boolean coll(float xx, float yy ) {
    	if (x<xx+5&&x+larg>xx+5&&y<yy+5&&y+longe>yy+5&&ouvert==false)
    		return true;
    		return false;
    }
}