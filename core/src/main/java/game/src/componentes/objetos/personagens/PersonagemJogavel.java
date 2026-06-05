package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

import game.src.componentes.interfaces.Controlador;

public class PersonagemJogavel extends Personagem implements Controlador {
    float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
        velocidade = 150;
    }

    @Override
    public void setSprite(String sprite) {
        super.setSprite(sprite);
        setRegion(7, 9, 32, 32);
        setSize(64, 64);
        setColor(1, 1, 1, 1);
        setOrigin(0, 0);
    }

    @Override
    public void andar(float x) {
        if (Gdx.input.isKeyPressed(Keys.RIGHT)) {
            andarFrente();
        }
        if (Gdx.input.isKeyPressed(Keys.LEFT)) {
            andarTras();
        }
    }

    private void andarFrente(){
        super.andar(velocidade);
        if(isFlipX()){
            flip(true, false);
        }
    }

    private void andarTras(){
        super.andar(velocidade * -1);
        if (!isFlipX()) {
            flip(true, false);
        }
    }

    @Override
    public void controles() {
        andar(velocidade);
        if (Gdx.input.isKeyJustPressed(Keys.Z)) {
            actionA();
        }
        if (Gdx.input.isKeyJustPressed(Keys.X)) {
            actionB();
        }
        if (Gdx.input.isKeyJustPressed(Keys.A)) {
            actionX();
        }
        if (Gdx.input.isKeyJustPressed(Keys.S)) {
            actionY();
        }
    }

    protected void actionA() {
        System.out.println("Action A");
    }

    protected void actionB() {
        System.out.println("Action B");
    }

    protected void actionX() {
        System.out.println("Action X");
    }

    protected void actionY() {
        System.out.println("Action Y");
    }
}
