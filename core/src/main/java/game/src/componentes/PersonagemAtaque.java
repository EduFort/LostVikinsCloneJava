package game.src.componentes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

public class PersonagemAtaque extends PersonagemJogavel {

    public PersonagemAtaque(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
        velocidade = 100;
        setTexture( new Texture(Gdx.files.internal("assets/Baelog.gif")));
        setRegion(7, 9, 32, 32);
        setSize(128, 128);
        setColor(1, 1, 1, 1);
        setOrigin(0, 0);
    }
    
    
}
