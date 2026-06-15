package game.src.componentes.Antigos.objetosAntigos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import game.src.componentes.Antigos.objetosAntigos.ObjetoColisivo;

public class Personagem extends ObjetoColisivo {
    private int vidas;
    private String sprite;

    public Personagem(float x, float y, int vidas, String sprite) {
        super(x, y);
        this.vidas = vidas;
        this.sprite = sprite;
        setSprite(sprite);
    }

    public void andar(float distancia){
        this.setX(getX() + (distancia * Gdx.graphics.getDeltaTime()));
    }

    public boolean isVivo() {
        return vidas==0;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void setSprite(String sprite) {
        setTexture( new Texture(Gdx.files.internal(sprite)));
    }
}
