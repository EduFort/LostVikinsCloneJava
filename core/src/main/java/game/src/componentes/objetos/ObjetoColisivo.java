package game.src.componentes.objetos;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

public abstract class ObjetoColisivo implements ObjetoBidimensional {
    protected Body corpo;
    protected BodyDef defCorpo;

    protected Fixture fixture;
    protected FixtureDef defFixture;

    public ObjetoColisivo(float x, float y, World mundo) {
        this(new Vector2(x, y), mundo);
    }

    public ObjetoColisivo(Vector2 posicao, World mundo) {
        configuraCorpo(posicao);
        configuraFixture();
        criaCorpo(mundo);
    }

    protected void configuraFixture() {
        defFixture = new FixtureDef();
    }

    protected void configuraCorpo(Vector2 posicao) {
        defCorpo = new BodyDef();
        defCorpo.position.set(posicao);
    }

    protected void criaCorpo(World mundo){
        corpo = mundo.createBody(defCorpo);

        Shape formato = defineFormato();
        if (formato != null) {
            defFixture.shape = formato;
        } else {
            throw new IllegalStateException("O formato (Shape) não pode ser nulo.");
        }
        defFixture.shape = formato;

        fixture = corpo.createFixture(defFixture);
        defFixture.shape = null; 
        formato.dispose();
    }

    protected abstract Shape defineFormato();

    @Override
    public Vector2 getPosicao() {
        return corpo.getPosition();
    }

}
