package game.src.componentes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class PersonagemJogavel extends Personagem{
    float velocidade;
    Texture teste = new Texture(Gdx.files.internal("assets/bucket.png"));

    public PersonagemJogavel(Vector2 posicao, int vidas, String sprite, boolean vivo) {
        super(posicao, 50, 100, vidas, sprite, vivo);
    }

    public PersonagemJogavel(float x, float y, int vidas, String sprite) {
        super(x, y, vidas, sprite);
    }
    
    @Override
    public void andar(float x){
        if(Gdx.input.isKeyPressed(Keys.LEFT)){
            super.andar(x * -1);
            setSprite("andandoE.png");
        }else if(Gdx.input.isKeyPressed(Keys.RIGHT)){
            super.andar(x);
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

    public void desenhar(SpriteBatch batch){
        batch.draw(teste, posicao.x, posicao.y);
    }
}
