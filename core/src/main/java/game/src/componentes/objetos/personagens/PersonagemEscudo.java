package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.FiltrosColisoes;

public class PersonagemEscudo extends PersonagemJogavel {
    private boolean escudoLevantado = false;
    private Fixture escudoFixture;

    public PersonagemEscudo(float x, float y, int vidas, String sprite, World mundo) {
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
        animacoes.adicionarAnimacao("parado", 10, 7, 1, 0.8f);
        animacoes.adicionarAnimacao("parado2", 62, 8, 1, 1f);
        animacoes.adicionarAnimacao("andando", 8, 47, 8, 0.1f);
        animacoes.adicionarAnimacao("andando2", 7, 87, 8, 0.1f);
        animacoes.adicionarAnimacao("caindo", 84, 253, 2, 0.8f);
        animacoes.adicionarAnimacao("caindo2", 41, 210, 2, 0.8f);
        animacoes.adicionarAnimacao("escalando", 6, 169, 4, 0.8f);
        animacoes.adicionarAnimacao("tomandoDano", 227, 209, 1, 1.5f);
        animacoes.adicionarAnimacao("morrendo", 350, 293, 4, 0.9f);
    }

    @Override
    public void setAnimacaoAtual() {
        if(subindoEscada){
            setAnimacao("escalando");
            return;
        }
        if (!escudoLevantado) {
            super.setAnimacaoAtual();
        } else {
            if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3)
                    && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                setAnimacao("andando2");
            }

            if (corpo.getLinearVelocity().y < -0.1f) {
                setAnimacao("caindo2");
                corpo.setGravityScale(0.2f); 
            } else {
                corpo.setGravityScale(1.0f); 
            }  
            if ((corpo.getLinearVelocity().x < 0.3 && corpo.getLinearVelocity().x > -0.3) && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
                setAnimacao("parado2");
            }
        }
    }

    @Override
    public void acaoDePersonagem1() {
        escudoLevantado = !escudoLevantado;
        if (escudoFixture != null) {
            corpo.destroyFixture(escudoFixture);
            escudoFixture = null;
        }
        FixtureDef def = constroiEscudo();
        escudoFixture = corpo.createFixture(def);
        def.shape.dispose();
    }

    public FixtureDef constroiEscudo() {
            PolygonShape shape = (PolygonShape) corpo.getFixtureList().first().getShape();
            Vector2 vertice = new Vector2();
            shape.getVertex(2, vertice);

            EdgeShape topoShape = new EdgeShape();
            if(escudoLevantado) {
                topoShape.set(new Vector2(-(vertice.x), vertice.y+0.02f), new Vector2(vertice.x, vertice.y+0.02f)); 
            } else {
                if(viradoParaDireita) {
                    topoShape.set(new Vector2(vertice.x, vertice.y), new Vector2(vertice.x, -vertice.y)); 
                } else {
                    topoShape.set(new Vector2(-vertice.x, vertice.y), new Vector2(-vertice.x, -vertice.y)); 
                }
            }

            FixtureDef fixtureEscudo = new FixtureDef();
            fixtureEscudo.shape = topoShape;
            fixtureEscudo.friction = 0f;
            fixtureEscudo.filter.categoryBits = FiltrosColisoes.ESCUDO;

            if(escudoLevantado) {
                fixtureEscudo.filter.maskBits = (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.INIMIGO | FiltrosColisoes.ATAQUE);
                
            } else {
                fixtureEscudo.filter.maskBits = (FiltrosColisoes.INIMIGO | FiltrosColisoes.ATAQUE);
            }

            return fixtureEscudo;
    }

    @Override
    public void acaoDePersonagem2() {
        acaoDePersonagem1();
    }
    
}
