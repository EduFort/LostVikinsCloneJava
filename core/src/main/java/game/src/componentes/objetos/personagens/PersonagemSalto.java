package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.GerenciadorDeAssets;

public class PersonagemSalto extends PersonagemJogavel {
    private boolean correndo=false;
    private float tempoCorrendo = 0f;

    public PersonagemSalto(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        tempoParaMorrer=4;
        tempoParaMorrer*=0.8;
    }

    @Override
    public void setSprite() {
        super.setSprite();
    }

    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 5, 5, 2, 6f);
        animacoes.adicionarAnimacao("andando", 6, 115, 8, 0.1f);
        animacoes.adicionarAnimacao("pulando", 6, 211, 2, 1.2f);
        animacoes.adicionarAnimacao("caindo", 72, 211, 2, 0.8f);
        animacoes.adicionarAnimacao("correndo", 4, 147, 8, 0.1f);
        animacoes.adicionarAnimacao("escalando", 5, 289, 4, 0.8f);
        animacoes.adicionarAnimacao("tomandoDano", 236, 398, 1, 0.9f);
        animacoes.adicionarAnimacao("morrendo", 410, 233, 4, 1f);

    }

    @Override
    public void setAnimacaoAtual() {
        if(!correndo) {
            super.setAnimacaoAtual();
            tempoCorrendo = 0f;

            if (corpo.getLinearVelocity().y > 0.1f && !subindoEscada && !tomandoDano) {
                setAnimacao("pulando");
            }
            
        } else {
            if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3) && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                setAnimacao("correndo");
                tempoCorrendo += Gdx.graphics.getDeltaTime();

                float duracaoCorrida = animacaoAtual.getAnimationDuration();
                if (tempoCorrendo >= (duracaoCorrida*3)) {
                    correndo = false;
                    tempoCorrendo = 0f;
                }
            } else {
                if(tempoCorrendo > 0) {
                    tempoCorrendo = 0f;
                }
                correndo = false;
            }
        }
    }

    @Override
    public void acaoDePersonagem1() {
        if(!correndo) {
            if (Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                corpo.applyLinearImpulse(0, 20f, corpo.getWorldCenter().x, corpo.getWorldCenter().y, true);
                GerenciadorDeAssets.getInstancia().getSound("pulo").play();
            }
        }
    }
    @Override
    public void acaoDePersonagem2() {
        if(!correndo) {
            correndo = true;
        }
    }
}
