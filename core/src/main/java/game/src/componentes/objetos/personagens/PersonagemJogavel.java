package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Controlavel;

public class PersonagemJogavel extends Personagem implements Controlavel {

    public PersonagemJogavel(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
    }

    @Override
    public void controles() {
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
        this.sprite.setSize(64, 64);
        this.sprite.setColor(1, 1, 1, 1);
        this.sprite.setOrigin(0, 0);
    }

    public void acaoDePersonagem1() {
        // TODO Auto-generated method stub
        System.out.println("Ação de Personagem 1 executada!");
    }

    public void acaoDePersonagem2() {
        // TODO Auto-generated method stub
        System.out.println("Ação de Personagem 2 executada!");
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
