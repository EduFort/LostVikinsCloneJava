package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.physics.box2d.World;

public class PersonagemSalto extends PersonagemJogavel {

    public PersonagemSalto(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
    }

    @Override
    public void setSprite() {
        super.setSprite();
    }
    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 5, 5, 2, 6f);
        animacoes.adicionarAnimacao("andando", 6, 115, 8, 0.1f);
        animacoes.adicionarAnimacao("pulando", 6, 211, 4, 0.5f);
    }
    
    @Override
    public void acaoDePersonagem1(){
        setAnimacao("pulando");
    }
}
