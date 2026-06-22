package game.src.componentes.objetos.terrenos;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.FiltrosColisoes;

public class Plataforma extends Terreno{

    public Plataforma(float x, float y, World mundo) {
        super(x, y, mundo);
    }

    public Plataforma(Vector2 posicao, World mundo) {
        super(posicao, mundo);
    }

    @Override
    protected void configuraCorpo(Vector2 posicao) {
        // TODO Auto-generated method stub
        super.configuraCorpo(posicao);
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();

        defFixture.filter.categoryBits = FiltrosColisoes.TERRENO;
        defFixture.filter.maskBits = (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.INIMIGO);
    }

    @Override    protected Shape defineFormato() {
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(200f, 0.5f);
        return forma;
    }

    @Override
    public float getAltura() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public float getLargura() {
        // TODO Auto-generated method stub
        return 0;
    }
    
    
}
