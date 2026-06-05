package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import game.src.componentes.objetos.ObjetoColisivo;

public class Personagem extends ObjetoColisivo {
    private int vidas;
    private boolean vivo;
    private String sprite;

    public Personagem(float x, float y, int vidas, String sprite) {
        super(x, y);
        this.vidas = vidas;
        this.vivo = true;
        setSprite(sprite);
    }

    protected void setSprite(String sprite) {
        setTexture( new Texture(Gdx.files.internal(sprite)));
    }

    public void andar(float x){
        this.setX(getX() + (x * Gdx.graphics.getDeltaTime()));
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public String getSprite() {
        return sprite;
    } 
}
