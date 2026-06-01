package game.src.componentes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Personagem extends ObjetoColisivo {
    int vidas;
    boolean vivo;
    String sprite;
    Rectangle shape;

    public Personagem(Vector2 posicao, float largura, float altura, int vidas, String sprite, boolean vivo) {
        super(posicao);
        this.vidas = vidas;
        this.vivo = vivo;
        setSprite(sprite);
    }

    public Personagem(float x, float y, int vidas, String sprite) {
        Vector2 posicao = new Vector2(x, y);
        this(posicao, 50, 100, vidas, sprite, true);
    }

    protected void setSprite(String sprite) {
        this.sprite = sprite;
        System.out.println(sprite);
    }

    public void andar(float x){
        this.posicao.x += x * Gdx.graphics.getDeltaTime();
    }

    @Override
    public boolean contains(Vector2 point){
        return shape.contains(point);
    }

    @Override
    public boolean contains(float x, float y){
        return shape.contains(x, y);
    }
}
