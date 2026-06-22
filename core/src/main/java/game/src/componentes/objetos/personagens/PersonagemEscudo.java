package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.physics.box2d.World;

public class PersonagemEscudo extends PersonagemJogavel {

    public PersonagemEscudo(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
    }
    
    @Override
    public void setSprite() {
        super.setSprite();
    }

    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 10, 8, 1, 1f);
        animacoes.adicionarAnimacao("andando", 8, 47, 8, 0.1f);
    }
}
