package game.src.componentes;

import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;

public class ObjetoDeJogo implements Shape2D{
    protected Vector2 posicao;

    public ObjetoDeJogo(float x, float y){
        posicao = new Vector2(x, y);
    }

    public ObjetoDeJogo(Vector2 posicao){
        this.posicao = posicao;
    }

    @Override
    public boolean contains(Vector2 point) {
        if(point.equals(posicao)){
            return true;
        }
        return false;
    }

    @Override
    public boolean contains(float x, float y) {
        if(posicao.x == x && posicao.y == y){
            return true;
        }
        return false;
    }

    public Vector2 getPosicao() {
        return posicao;
    }

    public float getX(){
        return posicao.x;
    }

    public float getY(){
        return posicao.y;
    }

    public void setPosicao(Vector2 posicao) {
        this.posicao = posicao;
    }
}
