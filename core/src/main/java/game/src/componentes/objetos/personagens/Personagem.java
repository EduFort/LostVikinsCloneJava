package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Animado;
import game.src.componentes.interfaces.Sumivel;
import game.src.componentes.objetos.ObjetoColisivo;
import game.src.gerenciadores.GerenciadorAnimacoes;

public class Personagem extends ObjetoColisivo implements Animado, Sumivel {
    protected GerenciadorAnimacoes animacoes;
    private Animation<TextureRegion> animacaoAtual;
    protected Sprite sprite;
    private int vidas;
    protected boolean viradoParaDireita = true;

    public Personagem(float x, float y, int vidas, String Sprite, World mundo) {
        super(x, y, mundo);
        this.vidas = vidas;
        setSprite();
        this.animacoes = new GerenciadorAnimacoes(Sprite);
        configurarAnimacoes();
        setAnimacao("parado");
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.density = 1.0f;
        defFixture.friction = 0.5f;
        defFixture.restitution = 0.0f;
    }

    @Override
    protected void configuraCorpo(Vector2 posicao) {
        super.configuraCorpo(posicao);
        defCorpo.type = BodyType.DynamicBody;
    }

    @Override
    protected Shape defineFormato() {
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(0.5f, 0.5f);
        return forma;
    }

    @Override
    public void setAnimacao(String nome) {
        this.animacaoAtual = animacoes.getAnimacao(nome);
        sprite.setRegion(animacaoAtual.getKeyFrame(0));
    }

    public void setSprite() {
        sprite = new Sprite();
    }

    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 0, 0, 1, 0.1f);
    }

    @Override
    public float getAltura() {
        return sprite.getHeight();
    }

    @Override
    public float getLargura() {
        return sprite.getWidth();
    }

    public int getVidas() {
        return vidas;
    }

    @Override
    public void sumir() {
        // TODO Auto-generated method stub
        if (!estaVivo()) {
            corpo.setActive(false);
        }
    }

    public void perderVida() {
        vidas--;
    }

    public boolean estaVivo() {
        return vidas > 0;
    }

    @Override
    public void desenhar(SpriteBatch batch, float tempoDeEstado) {
        if(corpo.getLinearVelocity().x < 0.3 && corpo.getLinearVelocity().x > -0.3) {
            setAnimacao("parado");
        }
        TextureRegion frameAtual = animacaoAtual.getKeyFrame(tempoDeEstado, true);
        sprite.setRegion(frameAtual);
        sprite.setFlip(!viradoParaDireita, false);
        sprite.setPosition(corpo.getPosition().x - sprite.getWidth() / 2,
                corpo.getPosition().y - sprite.getHeight() / 2);
        sprite.draw(batch);
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        sprite.draw(batch);
    }
}
