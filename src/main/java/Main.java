import zero.*;

public class Main extends GameApp {
    private Player player;

    @Override public void settings() {
        size(800, 500);
        title("bonk");
    }

    public void setup(){
        player = new Player(67, 67);
    }

    @Override public void update(double seconds) {
        player.update(this, seconds);
    }

    @Override public void draw() {
        background(Color.WHITE);
        player.draw(this);
    }
}