package game.src.componentes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;

public class PersonagemJogavel extends Personagem{
    float velocidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
        velocidade = 100;
        setTexture( new Texture(Gdx.files.internal("assets/Baelog.gif")));
        setRegion(7, 9, 32, 32);
        setSize(64, 64);
        setColor(1, 1, 1, 1);
        setOrigin(0, 0);
    }
    
    @Override
    public void andar(float x){
        if(Gdx.input.isKeyPressed(Keys.LEFT)){
            super.andar(x * -1);
            if(!isFlipX()){
                flip(true, false);
            }
            setSprite("andandoE.png");
        }else if(Gdx.input.isKeyPressed(Keys.RIGHT)){
            super.andar(x);
            if(isFlipX()){
                flip(true, false);
            }
            setRotation(0);
            setSprite("andandoD.png");
        }
        
    }

    public void andar(){
        if(Gdx.input.isKeyPressed(Keys.LEFT)){
            super.andar(velocidade * -1);
        }else if(Gdx.input.isKeyPressed(Keys.RIGHT)){
            super.andar(velocidade);
        }
    }

}
