import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public class detection {
    private double cox;
    private double coy;
    private int larg = 3500;
    private int longe= 3500;

    public void deplacer(double cox,double coy) {
        this.cox = cox;
        this.coy = coy;


    }
    public void range(Graphics g,GameContainer GC) {
        g.fillRect((float)(cox-larg/2-camera.getx()+GC.getWidth()/2),(float)(coy-longe/2-camera.gety()+GC.getHeight()/2),larg,longe);
    }
    public boolean touch(double x, double y) {
        if (x>cox-larg/2&&x<cox+larg/2&&y>coy-longe/2&&y<coy+longe/2)
        return true;
        return false;
    }
}