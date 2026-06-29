package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.physics.box2d.World;

public class PersonagemAtaque extends PersonagemJogavel {
    private boolean atacando = false;
    private boolean dispararProjetil = false;

    public PersonagemAtaque(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        tempoParaMorrer = 2;
        tempoParaMorrer *= 0.8;
    }

    @Override
    public void setSprite() {
        super.setSprite();
    }

    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 8, 10, 2, 8f);
        animacoes.adicionarAnimacao("andando", 13, 85, 8, 0.1f);
        animacoes.adicionarAnimacao("caindo", 13, 390, 2, 0.9f);
        animacoes.adicionarAnimacao("escalando", 13, 242, 4, 0.8f);
        animacoes.adicionarAnimacao("tomandoDano", 11, 513, 1, 0.9f);
        animacoes.adicionarAnimacao("morrendo", 355, 134, 2, 0.9f);
        animacoes.adicionarAnimacao("espadando", 12, 165, 4, 1f);
        animacoes.adicionarAnimacao("atirando", 12, 165, 4, 1f);
    }

    @Override
    public void acaoDePersonagem1() {
        if (!atacando) {
            setAnimacao("espadando");
            atacando = true;
            com.badlogic.gdx.utils.Timer.schedule(new com.badlogic.gdx.utils.Timer.Task() {
                @Override
                public void run() {
                    atacando = false;
                }
            }, 1f);
        }
    }

    @Override
    public void acaoDePersonagem2() {
        if (!atacando) {
            setAnimacao("atirando");
            atacando = true;
            com.badlogic.gdx.utils.Timer.schedule(new com.badlogic.gdx.utils.Timer.Task() {
                @Override
                public void run() {
                    atacando = false;
                }
            }, 1f);
            dispararProjetil = true;
        }
    }

    public boolean deveDispararProjetil() {
        return dispararProjetil;
    }

    public void resetarDisparo() {
        this.dispararProjetil = false;
    }
}
