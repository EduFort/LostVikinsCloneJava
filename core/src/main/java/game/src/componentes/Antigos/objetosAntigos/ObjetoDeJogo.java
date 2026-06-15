package game.src.componentes.Antigos.objetosAntigos;

import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class ObjetoDeJogo extends Sprite implements Shape2D{

    public ObjetoDeJogo(float x, float y){
        setPosition(x, y);
    }

    @Override
    public boolean contains(Vector2 point) {
        if(getX() == point.x && getY() == point.y){
            return true;
        }
        return false;
    }

    @Override
    public boolean contains(float x, float y) {
        if(getX() == x && getY() == y){
            return true;
        }
        return false;
    }

}
