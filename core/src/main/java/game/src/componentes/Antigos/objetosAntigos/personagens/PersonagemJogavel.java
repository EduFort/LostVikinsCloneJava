package game.src.componentes.Antigos.objetosAntigos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

import game.src.componentes.interfaces.Controlavel;

public class PersonagemJogavel extends Personagem implements Controlavel {
    float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
        velocidade = 150;
    }

    public void setSprite(String sprite) {
        super.setSprite(sprite);
        setRegion(7, 9, 32, 32);
        setSize(64, 64);
        setColor(1, 1, 1, 1);
        setOrigin(0, 0);
    }

    @Override
    public void andar(float x) {
        if (Gdx.input.isKeyPressed(Keys.D)) {
            andarDireita();
        }
        if (Gdx.input.isKeyPressed(Keys.A)) {
            andarEsquerda();
        }
    }

    private void andarDireita(){
        super.andar(velocidade);
        if(isFlipX()){
            flip(true, false);
        }
    }

    private void andarEsquerda(){
        super.andar(velocidade * -1);
        if (!isFlipX()) {
            flip(true, false);
        }
    }

    @Override
    public void controles() {
        andar(velocidade);
        if (Gdx.input.isKeyJustPressed(Keys.J)) {
            actionAcao1();
        }
        if (Gdx.input.isKeyJustPressed(Keys.K)) {
            actionAcao2();
        }
        if (Gdx.input.isKeyJustPressed(Keys.R)) {
            actionUsar();
        }
        if (Gdx.input.isKeyJustPressed(Keys.ENTER)) {
            actionConfirmar();  
        }
    }

    protected void actionConfirmar() {
        System.out.println("Action A");
    }

    protected void actionAcao1() {
        System.out.println("Action B");
    }

    protected void actionUsar() {
        System.out.println("Action X");
    }

    protected void actionAcao2() {
        System.out.println("Action Y");
    }
}
