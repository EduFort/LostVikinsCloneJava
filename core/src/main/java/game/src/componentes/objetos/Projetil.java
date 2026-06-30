package game.src.componentes.objetos;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Desenhavel;
import game.src.gerenciadores.FiltrosColisoes;
import game.src.gerenciadores.GerenciadorDeAssets;

public class Projetil extends ObjetoColisivo implements Desenhavel{
    private Sprite sprite;
    private boolean marcadoParaSumir = false;
    private boolean aliado;

    public Projetil(float x, float y, boolean viradoParaDireita, String Sprite, World mundo, float vel, boolean aliado) {
        if (!viradoParaDireita) {
            x -= 0.6;
            vel = -vel;
        } else {
            x += 0.6;
        }
        super(x, y, mundo);
        this.aliado = aliado;

        TextureRegion textura = new TextureRegion(GerenciadorDeAssets.getInstancia().getTexture(Sprite));
        this.sprite = new Sprite(textura);
        this.sprite.setSize(1f, 1f);

        if (!viradoParaDireita) {
            sprite.flip(true, false);
        }

        this.corpo.setGravityScale(0f);
        this.corpo.setBullet(true);
        this.corpo.setUserData(this);
        this.corpo.getFixtureList().first().setUserData(this);

        com.badlogic.gdx.physics.box2d.Filter filtro = this.corpo.getFixtureList().first().getFilterData();
        filtro.categoryBits = (short) FiltrosColisoes.ATAQUE;
        filtro.maskBits = aliado
                ? (short) (FiltrosColisoes.INIMIGO | FiltrosColisoes.TERRENO)
                : (short) (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.TERRENO);
        this.corpo.getFixtureList().first().setFilterData(filtro);

        this.corpo.setLinearVelocity(new Vector2(vel, 0));
    }

    @Override
    public float getLargura() {
        return sprite.getWidth() / 2;
    }

    @Override
    public float getAltura() {
        return sprite.getHeight() / 2;
    }

    @Override
    public Shape defineFormato() {
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(0.5f, 0.2f);
        return forma;
    }

    @Override
    public void configuraFixture() {
        super.configuraFixture();
        defFixture.density = 1.0f;
        defFixture.friction = 0.5f;
        defFixture.restitution = 0.0f;
        defFixture.filter.categoryBits = (short) FiltrosColisoes.ATAQUE;
        defFixture.filter.maskBits = (short) (FiltrosColisoes.INIMIGO | FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.TERRENO);
    }

    @Override
    public void configuraCorpo(Vector2 posicao) {
        defCorpo = new BodyDef();
        defCorpo.fixedRotation = true;
        defCorpo.type = BodyType.DynamicBody;
        defCorpo.bullet = true;
        defCorpo.position.set(posicao);
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        if (corpo != null && sprite != null) {
            sprite.setPosition(corpo.getPosition().x - sprite.getWidth() / 2,
                    corpo.getPosition().y - sprite.getHeight() / 2);
            sprite.draw(batch);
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
    public boolean estaMarcadoParaSumir() {
        return marcadoParaSumir;
    }

    public void marcarParaSumir() {
        marcadoParaSumir=true;
    }
    public boolean getTime() {
        return aliado;
    }

}