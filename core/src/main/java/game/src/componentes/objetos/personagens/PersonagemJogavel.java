package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Controlavel;
import game.src.componentes.interfaces.Movimentavel;

public class PersonagemJogavel extends Personagem implements Controlavel, Movimentavel {
    private float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        this.velocidade = 4f;
    }

    @Override
    protected void configuraCorpo(Vector2 posicao) {
        super.configuraCorpo(posicao);

    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(2f, 2f);
        defFixture.shape = forma;

        forma.dispose();
    }

    @Override
    public void movimentar(float multiplicador) {
        if (multiplicador > 0) {
            if (corpo.getLinearVelocity().x < velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
                sprite.setFlip(false, false);
            }
        } else{
            if (corpo.getLinearVelocity().x > velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
                sprite.setFlip(true, false);
            }
        }

    }

    @Override
    public void controles() {
        if (Gdx.input.isKeyPressed(Keys.D)) {
            movimentar(1);
        }
        if (Gdx.input.isKeyPressed(Keys.A)) {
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
    public void setSprite(String sprite) {
        super.setSprite(sprite);
        this.sprite.setRegion(7, 9, 32, 32);
        this.sprite.setSize(1.0f, 1.0f);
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
