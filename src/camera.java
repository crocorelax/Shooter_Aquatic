public class camera {
	public static double x,y=0;
	public static double zoom=1;
	
	public static void zoom() {
		zoom*=1.2;
	}
	
	public static void dezoom() {
		zoom*=0.8;
	}
	
	public static void setx(double a) {
		x=a;
	}
	public static void sety(double a) {
		y=a;
	}
	public static double getx() {
		return x;
	}
	public static double gety() {
		return y;
	}
	
	public static double getzoom(){
		return zoom;
	}
	
	public static void setzoom(double x) {
		zoom=x;
	}
	
	public static void reset(){
		x=0;
		y=0;
		zoom=1;
	}

}
