package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Desenhavel;
import game.src.componentes.interfaces.Movimentavel;
import game.src.componentes.interfaces.Sumivel;
import game.src.componentes.objetos.ObjetoColisivo;

public class Personagem extends ObjetoColisivo implements Desenhavel, Movimentavel, Sumivel{
    protected Sprite sprite;
    private int vidas;

    public Personagem(float x, float y, int vidas, String Sprite, World mundo) {
        super(x, y, mundo);
        this.vidas = vidas;
        setSprite(Sprite);
    }

    public void setSprite(String sprite) {
        // TODO Auto-generated method stub
        this.sprite.setTexture( new Texture(Gdx.files.internal(sprite)));
        this.sprite.setPosition(corpo.getPosition().x, corpo.getPosition().y);
    }

    public int getVidas() {
        return vidas;
    }

    @Override
    protected void configuraCorpo(Vector2 posicao) {
        super.configuraCorpo(posicao);
        defCorpo.type = BodyType.DynamicBody;
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.density = 1.0f;
        defFixture.friction = 0.5f;
        defFixture.restitution = 0.0f;
    }

    @Override
    protected Shape defineFormato() {
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(2f, 2f);
        return forma;
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        batch.draw(sprite, sprite.getX(), sprite.getY());
    }

    @Override
    public void movimentar() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void sumir() {
        // TODO Auto-generated method stub
        if(!estaVivo()) {
            corpo.setActive(false);
        }
    }

    public void perderVida() {
        vidas--;
    }

    public boolean estaVivo() {
        return vidas > 0;
    }
    
}
