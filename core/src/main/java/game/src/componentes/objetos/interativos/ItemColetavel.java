package game.src.componentes.objetos.interativos;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Desenhavel;
import game.src.componentes.interfaces.Interagivel;
import game.src.componentes.interfaces.Sumivel;
import game.src.componentes.objetos.ObjetoColisivo;
import game.src.gerenciadores.FiltrosColisoes;
import game.src.gerenciadores.GerenciadorDeAssets;

public class ItemColetavel extends ObjetoColisivo implements Interagivel, Desenhavel, Sumivel {

    private boolean coletado = false;
    private Sprite sprite;
    private String id;

    public ItemColetavel(float x, float y, World mundo, String id) {
        super(x, y, mundo);
        Texture tex = GerenciadorDeAssets.getInstancia().getTexture(id);
        sprite = new Sprite(tex);
        sprite.setSize(1f, 1f);
        corpo.setUserData(this);
        this.id=id;
    }

    @Override
    protected Shape defineFormato() {
        CircleShape circulo = new CircleShape();
        circulo.setRadius(0.4f);
        return circulo;
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.isSensor = true;
        defFixture.filter.categoryBits = FiltrosColisoes.ITEM_COLETAVEL;
        defFixture.filter.maskBits = (short) (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.INVENCIVEL);
    }

    public boolean isColetado() {
        return coletado;
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        if (!coletado) {
            sprite.setPosition(
                corpo.getPosition().x - sprite.getWidth() / 2,
                corpo.getPosition().y - sprite.getHeight() / 2
            );
            sprite.draw(batch);
        }
    }

    @Override
    public float getLargura() { return sprite.getWidth(); }

    @Override
    public float getAltura() { return sprite.getHeight(); }

    public Texture getTexture() {
        return sprite.getTexture();
    }

    @Override
    public boolean contains(float x, float y) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'contains'");
    }

    @Override
    public void interagir() {
        if (!coletado) {
            coletado = true;
            corpo.setActive(false);
            GerenciadorDeAssets.getInstancia().getSound("item").play();
        }
    }

    @Override
    public void sumir(World mundo) {
        if (this.corpo != null) {
            mundo.destroyBody(this.corpo);
            this.corpo = null;
        }
    }

    @Override
    public boolean contains(Vector2 point) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'contains'");
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean estaMarcadoParaSumir() {
        return isColetado();
    }
}