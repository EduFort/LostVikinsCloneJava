package game.src.componentes.objetos.terrenos;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.ObjetoColisivo;

public abstract class Terreno extends ObjetoColisivo {

    public Terreno(float x, float y, World mundo) {
        super(x, y, mundo);
        corpo.setUserData(this);
    }

    public Terreno(Vector2 posicao, World mundo) {
        super(posicao, mundo);
        corpo.setUserData(this);
    }
}
