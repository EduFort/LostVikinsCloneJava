package game.src.componentes.objetos.interativos;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.ObjetoColisivo;
import game.src.gerenciadores.FiltrosColisoes;
import game.src.gerenciadores.GerenciadorDeAssets;

public class ItemColetavel extends ObjetoColisivo {

    private boolean coletado = false;
    private Sprite sprite;

    public ItemColetavel(float x, float y, World mundo) {
        super(x, y, mundo);
        Texture tex = GerenciadorDeAssets.getInstancia().getTexture("fruta");
        sprite = new Sprite(tex);
        sprite.setSize(1f, 1f);
        corpo.getFixtureList().first().setUserData(this);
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
        defFixture.filter.maskBits = FiltrosColisoes.PERSONAGEM_JOGAVEL;
    }

    public void coletar() {
        if (!coletado) {
            coletado = true;
            corpo.setActive(false);
            GerenciadorDeAssets.getInstancia().getSound("item").play();
        }
    }

    public boolean isColetado() {
        return coletado;
    }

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
}