package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.GerenciadorDeAssets;

public class PersonagemAtaque extends PersonagemJogavel {
    private boolean atacando = false;
    private boolean dispararProjetil = false;

    public PersonagemAtaque(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        tempoParaMorrer = 1.6f;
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
        animacoes.adicionarAnimacao("escalando", 13, 242, 4, 112, 0.8f);
        animacoes.adicionarAnimacao("tomandoDano", 11, 513, 1, 0.9f);
        animacoes.adicionarAnimacao("morrendo", 355, 134, 2, 0.9f);
        animacoes.adicionarAnimacao("espadando", 12, 165, 4, 142, 0.4f);
        animacoes.adicionarAnimacao("atirando", 14, 127, 8, 296, 0.2f);
    }

    @Override
    public void controles(){
        if(!atacando){
            super.controles();
        }
    }

    @Override
    public void atualizar() {
        super.atualizar();
        if(atacando){
            if(animacaoAtual != null && animacaoAtual.isAnimationFinished(tempoDeEstado)){
                atacando = false;
            }
        }
    }

    @Override
    public void setAnimacaoAtual() {
        if(!atacando){
            super.setAnimacaoAtual();
        }
    }

    @Override
    public void acaoDePersonagem1() {
        if (!atacando) {
            setAnimacao("espadando");
            GerenciadorDeAssets.getInstancia().getSound("espada").play();
            animacaoAtual.setPlayMode(com.badlogic.gdx.graphics.g2d.Animation.PlayMode.NORMAL); 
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
            GerenciadorDeAssets.getInstancia().getSound("flecha").play();
            animacaoAtual.setPlayMode(com.badlogic.gdx.graphics.g2d.Animation.PlayMode.NORMAL);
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

    public boolean getAtacando() {
        return atacando;
    }
}
