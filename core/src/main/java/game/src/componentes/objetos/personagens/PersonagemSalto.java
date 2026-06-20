package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.physics.box2d.World;

public class PersonagemSalto extends PersonagemJogavel {

    public PersonagemSalto(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
    }
    
}
