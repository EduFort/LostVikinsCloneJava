package game.src.componentes;

import com.badlogic.gdx.Gdx;

public class Personagem extends ObjetoColisivo {
    int vidas;
    boolean vivo;
    String sprite;

    public Personagem(float x, float y, int vidas, String sprite) {
        super(x, y);
        this.vidas = vidas;
        this.vivo = true;
        setSprite(sprite);
    }

    protected void setSprite(String sprite) {
        this.sprite = sprite;
    }

    public void andar(float x){
        this.setX(getX() + (x * Gdx.graphics.getDeltaTime()));
    }
}
