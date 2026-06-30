package game.src.componentes.externos;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.ObjetoColisivo;
import game.src.gerenciadores.FiltrosColisoes;

public abstract class Sensor extends ObjetoColisivo {
    
    public Sensor(float x, float y, World mundo) {
        super(new Vector2(x, y), mundo);
        corpo.setUserData(this);
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.isSensor = true;
        defFixture.filter.categoryBits = FiltrosColisoes.SENSOR;
        defFixture.filter.maskBits = FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.INIMIGO;
    }
}
