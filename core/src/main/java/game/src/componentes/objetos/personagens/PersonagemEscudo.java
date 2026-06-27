package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.World;

public class PersonagemEscudo extends PersonagemJogavel {
    private boolean escudoLevantado = false;

    public PersonagemEscudo(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
    }
    
    @Override
    public void setSprite() {
        super.setSprite();
    }

    @Override
    public void configurarAnimacoes() {
        //animacoes.adicionarAnimacao("parado", 10, 8, 1, 1f);
        animacoes.adicionarAnimacao("parado", 62, 200, 2, 0.8f);
        animacoes.adicionarAnimacao("parado2", 62, 8, 1, 1f);
        animacoes.adicionarAnimacao("andando", 8, 47, 8, 0.1f);
        animacoes.adicionarAnimacao("andando2", 7, 87, 8, 0.1f);
        animacoes.adicionarAnimacao("caindo", 62, 200, 2, 0.8f);
        animacoes.adicionarAnimacao("caindo2", 35, 90, 2, 0.8f);
    }

    @Override
    public void setAnimacaoAtual() {
        if(!escudoLevantado) {
            super.setAnimacaoAtual();
        } else {
            if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3) && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                setAnimacao("andando2");
            }

            if (corpo.getLinearVelocity().y < -0.1f) {
                setAnimacao("caindo2");
            }
            
            if ((corpo.getLinearVelocity().x < 0.3 && corpo.getLinearVelocity().x > -0.3) && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                setAnimacao("parado2");
            }
        }
    }

    @Override
    public void acaoDePersonagem1() {
        escudoLevantado = !escudoLevantado;
        
    }

    @Override
    public void acaoDePersonagem2() {
        acaoDePersonagem1();
    }
}
