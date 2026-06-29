package game.src.componentes.objetos.personagens.inimigos;

import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Movimentavel;
import game.src.componentes.objetos.personagens.Personagem;
import game.src.gerenciadores.FiltrosColisoes;
import game.src.gerenciadores.GerenciadorDeAssets;

public class Inimigo extends Personagem implements Movimentavel {
    private float velocidade;

    public Inimigo(int vidas, String Sprite, World mundo) {
        super(vidas, Sprite, mundo);
        this.velocidade = 1f;
        corpo.setUserData(this);
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.filter.categoryBits = FiltrosColisoes.INIMIGO;
        defFixture.filter.maskBits = (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.TERRENO
                | FiltrosColisoes.ESCADA | FiltrosColisoes.ESCUDO | FiltrosColisoes.ATAQUE);
    }


    @Override
    public void movimentar(float multiplicador) {
        corpo.setLinearVelocity(velocidade * multiplicador, corpo.getLinearVelocity().y);
    }

    @Override
    public void setAnimacaoAtual() {
        super.setAnimacaoAtual();
        if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3)
                && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
            setAnimacao("andando");
        }
    }

    @Override
    public void setSprite() {
        super.setSprite();
        this.sprite.setSize(2.0f, 2.0f);
        this.sprite.setColor(1, 1, 1, 1);
        this.sprite.setOrigin(0, 0);
    }

    @Override
    public void perderVida(){
        super.perderVida();
        GerenciadorDeAssets.getInstancia().getSound("acertoNoInimigo").play();
        if(!estaVivo()) {
            marcadoParaMorrer = true;
        }
    }
}
