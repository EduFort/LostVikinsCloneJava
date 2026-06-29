package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Animado;
import game.src.componentes.interfaces.Sumivel;
import game.src.componentes.objetos.ObjetoColisivo;
import game.src.gerenciadores.GerenciadorAnimacoes;
import game.src.gerenciadores.GerenciadorMapa;

public class Personagem extends ObjetoColisivo implements Animado, Sumivel {
    protected GerenciadorAnimacoes animacoes;
    protected Animation<TextureRegion> animacaoAtual;
    protected Sprite sprite;
    private int vidas;
    protected boolean viradoParaDireita = true;
    protected boolean marcadoParaMorrer = false;
    protected float tempoParaMorrer;
    protected boolean tomandoDano;
    protected float tempoDeEstado;

    public Personagem(float x, float y, int vidas, String Sprite, World mundo) {
        super(x, y, mundo);
        this.vidas = vidas;
        setSprite();
        this.animacoes = new GerenciadorAnimacoes(Sprite);
        configurarAnimacoes();
        setAnimacao("parado");
        GerenciadorMapa.getInstancia().getMapaAtual().getSpawn(this.getClass().getSimpleName());
        tempoDeEstado = 0f;
    }

    public Personagem(int vidas, String Sprite, World mundo) {
        Vector2 posicao = new Vector2();
        this(posicao.x, posicao.y, vidas, Sprite, mundo);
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
        defCorpo = new BodyDef();
        posicao = GerenciadorMapa.getInstancia().getMapaAtual().getSpawn(this.getClass().getSimpleName());
        defCorpo.fixedRotation = true;

        if (posicao == null) {
            throw new IllegalStateException("Spawn não encontrado!");
        }
        defCorpo.position.set(posicao);
        defCorpo.type = BodyType.DynamicBody;
    }

    @Override
    protected Shape defineFormato() {
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(0.75f, 0.98f);
        return forma;
    }

    @Override
    public void setAnimacao(String nome) {
        this.animacaoAtual = animacoes.getAnimacao(nome);
        sprite.setRegion(animacaoAtual.getKeyFrame(0));
        tempoDeEstado = 0;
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
        return sprite.getHeight() / 2;
    }

    @Override
    public float getLargura() {
        return sprite.getWidth() / 2;
    }

    public int getVidas() {
        return vidas;
    }

    @Override
    public void sumir(World mundo) {
        if (this.corpo != null) {
            mundo.destroyBody(this.corpo);
            this.corpo = null;
        }
    }

    public void perderVida() {
        vidas--;
    }

    public void ganharVida() {
        if (vidas < 4) {
            vidas++;
        }
    }

    public boolean estaVivo() {
        return vidas > 0;
    }

    public void atualizar() {
        tempoDeEstado += Gdx.graphics.getDeltaTime();
        setAnimacaoAtual();
    }

    @Override
    public boolean estaMarcadoParaSumir() {
        return marcadoParaMorrer;
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        TextureRegion frameAtual = animacaoAtual.getKeyFrame(tempoDeEstado, true);
        sprite.setRegion(frameAtual);
        sprite.setFlip(!viradoParaDireita, false);
        sprite.setPosition(corpo.getPosition().x - sprite.getWidth() / 2,
                corpo.getPosition().y - sprite.getHeight() / 2);
        sprite.draw(batch);
    }

    public void setAnimacaoAtual() {
        if (corpo.getLinearVelocity().x < 0.3 && corpo.getLinearVelocity().x > -0.3
                && corpo.getLinearVelocity().y <= 0.3) {
            if(animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("parado"))) {
                setAnimacao("parado");
                return;
            }
        }
    }

    @Override
    public void dispose() {
        if (sprite != null) {
            sprite.getTexture().dispose();
        }
    }

    public boolean isViradoParaDireita() {
        return viradoParaDireita;
    }
}