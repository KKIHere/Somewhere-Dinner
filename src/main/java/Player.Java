import zero.*;

public class Player {
    private double x;
    private double y;
    private double heldy=0;
    private double speed=50;
    private double deCel=20;
    private double veloX=0;
    private double xBound=50;
    private double veloY=0;
    public Player(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void update(GameApp app, double seconds) {
        if(horozontal!=0&&veloX<xBound) {
            veloX += speed*seconds+speed;
        }else if(veloX!=0){
            if(veloX>0){
                veloX = Math.max(0, veloX - deCel*seconds);
            }
            if(veloX<0){
                veloX = Math.min(0, veloX + deCel * seconds);
            }
        }
        x+=veloX;

        if (app.keyDown(Key.DOWN)) {
            if (heldy < 10) heldy += 0.1;
            y += 5 * heldy;
        } else if (app.keyDown(Key.UP)) {
            if (heldy < 10) heldy += 0.1;
            y -= 5 * heldy;
        } 

        if (x > 800) x = 0;
        if (x < 0)   x = 800;
        if (y > 500) y = 0;
        if (y < 0)   y = 500;
    }

    public void draw(GameApp app) {
        app.circle(x, y, 40);
    }
}