import zero.*;

public class Main extends GameApp {
    private double x=0;
    private double y=0;
    private double heldx=0;
    private double heldy=0;
    @Override public void settings() { 
        size(800,500);
        title("bonk");
     }
    @Override
    public void update(double seconds) {
        if (keyDown(Key.RIGHT)) {
            if(heldx<10){
                heldx+=0.1;
            }
            x+=5*heldx;
        }else if (keyDown(Key.LEFT)) {
            if(heldx<10){
                heldx+=0.1;
            }
            x-=5*heldx;
        }else{
            heldx=0;
        }
        if (keyDown(Key.DOWN)) {
            if(heldy<10){
                heldy+=0.1;
            }
            y+=5*heldy;
        }else if (keyDown(Key.UP)) {
            if(heldy<10){
                heldy+=0.1;
            }
            y-=5*heldy;
        }else{
            heldy=0;
        }

        if(x>800){
            x=0;
        }
        if(x<0){
            x=800;
        }
        if(y>500){
            y=0;
        }
        if(y<0){
            y=500;
        }
    }
    @Override
    public void draw() {
        background(Color.WHITE);
        circle(x, y, 40);
    }
}
