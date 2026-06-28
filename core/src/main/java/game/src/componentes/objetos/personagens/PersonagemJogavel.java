package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Controlavel;
import game.src.componentes.interfaces.Movimentavel;
import game.src.gerenciadores.FiltrosColisoes;

public class PersonagemJogavel extends Personagem implements Controlavel, Movimentavel {
    private float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        this.velocidade = 16f;
    }

    @Override
    protected void configuraCorpo(Vector2 posicao) {
        super.configuraCorpo(posicao);

    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.filter.categoryBits = FiltrosColisoes.PERSONAGEM_JOGAVEL;
        defFixture.filter.maskBits = (FiltrosColisoes.INIMIGO | FiltrosColisoes.TERRENO | FiltrosColisoes.TERRENO_MOVEL | FiltrosColisoes.ESCUDO);

    }

    @Override
    public void movimentar(float multiplicador) {
        if (multiplicador > 0) {
            if (corpo.getLinearVelocity().x < velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
            }
        } else{
            if (corpo.getLinearVelocity().x > velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
            }
        }
    }

    @Override
    public void controles() {
        if (Gdx.input.isKeyPressed(Keys.D)) {
            viradoParaDireita = true;
            movimentar(1);
        }
        if (Gdx.input.isKeyPressed(Keys.A)) {
            viradoParaDireita = false;
            movimentar(-1);
        }
        if (Gdx.input.isKeyJustPressed(Keys.J)) {
            acaoDePersonagem1();
        }
        if (Gdx.input.isKeyJustPressed(Keys.K)) {
            acaoDePersonagem2();
        }
        if (Gdx.input.isKeyJustPressed(Keys.R)) {
            acaoUsar();
        }
        if (Gdx.input.isKeyJustPressed(Keys.ENTER)) {
            acaoConfirmar();
        }
    }

    @Override
    public void setAnimacaoAtual() {
        super.setAnimacaoAtual();
        if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3) && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
            setAnimacao("andando");
        }

        if (corpo.getLinearVelocity().y < -0.1f) {
            setAnimacao("caindo");
        }
    }
    @Override
    public void setSprite() {
        super.setSprite();
        this.sprite.setSize(2.0f, 2.0f);
        this.sprite.setColor(1, 1, 1, 1);
        this.sprite.setOrigin(0, 0);
    }

    public void acaoDePersonagem1() {
        // TODO Auto-generated method stub
        System.out.println("Ação de Personagem 1 executada!");
        System.out.println("Posição do personagem: " + getPosicao());
    }

    public void acaoDePersonagem2() {
        // TODO Auto-generated method stub
        System.out.println("Ação de Personagem 2 executada!");
        System.out.println("Velocidade do personagem: " + corpo.getLinearVelocity());
    }

    public void acaoUsar() {
        // TODO Auto-generated method stub
        System.out.println("Ação Usar executada!");
    }

    public void acaoConfirmar() {
        // TODO Auto-generated method stub
        System.out.println("Ação Confirmar executada!");
    }
}
