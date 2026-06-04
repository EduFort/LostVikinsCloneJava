package game.src.componentes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

public class PersonagemJogavel extends Personagem {
    float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
    }

    @Override
    public void andar(float x) {
        if (Gdx.input.isKeyPressed(Keys.LEFT)) {
            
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

    public void controles() {
        if (Gdx.input.isKeyPressed(Keys.RIGHT)) {
            andarFrente();
        }
        if (Gdx.input.isKeyPressed(Keys.LEFT)) {
            andarTras();
        }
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
