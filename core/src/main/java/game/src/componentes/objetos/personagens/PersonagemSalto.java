package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.GerenciadorDeAssets;

public class PersonagemSalto extends PersonagemJogavel {
    private boolean correndo = false;
    private float tempoCorrendo = 0f;

    public PersonagemSalto(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        tempoParaMorrer = 3.2f;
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
    public void atualizar() {
        super.atualizar();
        if (correndo) {
            tempoCorrendo += Gdx.graphics.getDeltaTime();
            if ((corpo.getLinearVelocity().x < 0.3 && corpo.getLinearVelocity().x > -0.3)
                    && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {

                tempoCorrendo = 0f;
                correndo = false;
            }
        }
        if (tempoCorrendo >= (animacoes.getAnimacao("correndo").getAnimationDuration() * 3)) {
            correndo = false;
            tempoCorrendo = 0f;
        }
    }

    @Override
    public void setAnimacaoAtual() {

        if (correndo) {
            if (animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("correndo"))) {
                setAnimacao("correndo");
            }
            return;
        }
        super.setAnimacaoAtual();
        if (corpo.getLinearVelocity().y > 0.1f && !subindoEscada && !tomandoDano) {
            if (animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("pulando"))) {
                setAnimacao("pulando");
                return;
            }
        }

    }

    @Override
    public void acaoDePersonagem1() {
        if (!correndo) {
            if (Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                corpo.applyLinearImpulse(0, 20f, corpo.getWorldCenter().x, corpo.getWorldCenter().y, true);
                GerenciadorDeAssets.getInstancia().getSound("pulo").play();
            }
        }
    }

    @Override
    public void acaoDePersonagem2() {
        if (!correndo) {
            tempoCorrendo = 0f;
            correndo = true;
        }
    }
}