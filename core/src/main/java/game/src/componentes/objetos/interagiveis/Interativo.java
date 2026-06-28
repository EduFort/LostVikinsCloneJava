package game.src.componentes.objetos.interagiveis;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.ObjetoColisivo;

public class Interativo extends ObjetoColisivo {
    public Interativo(float x, float y, World mundo) {
        super(x, y, mundo);
    }

    public Interativo(Vector2 posicao, World mundo) {
        super(posicao, mundo);
    }

    @Override
    protected Shape defineFormato() {
        // Defina o formato do objeto interativo aqui
        return null; // Retorne o Shape apropriado
    }

    @Override
    public float getLargura() {
        // TODO Auto-generated method stub
        return 0.f;
    }

    @Override
    public float getAltura() {
        // TODO Auto-generated method stub
        return 0.f;
    }
    
}
