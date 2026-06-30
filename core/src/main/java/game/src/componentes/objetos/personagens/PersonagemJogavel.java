package game.src.componentes.objetos.personagens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Controlavel;
import game.src.componentes.interfaces.Movimentavel;
import game.src.componentes.objetos.interativos.Escada;
import game.src.gerenciadores.FiltrosColisoes;
import game.src.gerenciadores.GerenciadorDeAssets;
import game.src.gerenciadores.GerenciadorInterativos;
import game.src.componentes.objetos.interativos.ItemColetavel;
import game.src.gerenciadores.Inventario;

public class PersonagemJogavel extends Personagem implements Controlavel, Movimentavel {
    private float velocidade;
    private Escada escadaAtual;
    protected boolean subindoEscada;
    private Inventario inventario;
    private float cronometroInvencibilidade;

    public PersonagemJogavel(float x, float y, int vidas, String sprite, World mundo) {
        super(x, y, vidas, sprite, mundo);
        this.velocidade = 24f;
        this.subindoEscada = false;
        this.inventario = new Inventario();
        corpo.getFixtureList().first().setUserData(this);
        this.cronometroInvencibilidade = 0f;
        corpo.setUserData(this);
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.filter.categoryBits = FiltrosColisoes.PERSONAGEM_JOGAVEL;
        defFixture.filter.maskBits = (FiltrosColisoes.INIMIGO | FiltrosColisoes.TERRENO
                | FiltrosColisoes.ESCADA | FiltrosColisoes.ITEM_COLETAVEL | FiltrosColisoes.ATAQUE
                | FiltrosColisoes.ESCUDO | FiltrosColisoes.SENSOR);
    }

    @Override
    public void atualizar() {
        super.atualizar();
        if (cronometroInvencibilidade > 0) {
            cronometroInvencibilidade -= Gdx.graphics.getDeltaTime(); // Diminui o tempo que passou

            // O tempo acabou exatamente AGORA!
            if (cronometroInvencibilidade <= 0) {
                cronometroInvencibilidade = 0;
                tomandoDano = false; // Libera os controles do jogador
                setColisaoPadrao();
                corpo.setGravityScale(1);
            }
        }
        if (subindoEscada && corpo.getLinearVelocity().y > 0.1f) {
            sairEscadaCima();
        }
    }

    @Override
    public void movimentar(float multiplicador) {
        if (multiplicador > 0) {
            if (corpo.getLinearVelocity().x < velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
            }
        } else {
            if (corpo.getLinearVelocity().x > velocidade * multiplicador) {
                corpo.applyForceToCenter(velocidade * multiplicador, 0, true);
            }
        }
    }

    @Override
    public void controles() {
        if (!tomandoDano) {
            if (Gdx.input.isKeyPressed(Keys.W)) {
                if (subindoEscada) {
                    corpo.applyForceToCenter(0, velocidade, true);
                } else {
                    for (Escada escada : GerenciadorInterativos.getInstancia().getEscadas()) {
                        escada.clicar(this, Keys.W);
                    }
                }
            }
            if (Gdx.input.isKeyPressed(Keys.S)) {
                if (subindoEscada) {
                    corpo.applyForceToCenter(0, -velocidade, true);
                } else {
                    for (Escada escada : GerenciadorInterativos.getInstancia().getEscadas()) {
                        escada.clicar(this, Keys.S);
                    }
                }
            }

            if (Gdx.input.isKeyPressed(Keys.D)) {
                sairEscada();
                viradoParaDireita = true;
                movimentar(1);

            }
            if (Gdx.input.isKeyPressed(Keys.A)) {
                sairEscada();
                viradoParaDireita = false;
                movimentar(-1);
            }
            if (!subindoEscada) {
                if (Gdx.input.isKeyJustPressed(Keys.J)) {
                    acaoDePersonagem1();
                }
                if (Gdx.input.isKeyJustPressed(Keys.K)) {
                    acaoDePersonagem2();
                }
                if (Gdx.input.isKeyJustPressed(Keys.R)) {
                    acaoUsar();
                }
                if (Gdx.input.isKeyJustPressed(Keys.ENTER)) {
                    acaoConfirmar();
                }
            }
        }
    }

    @Override
    public void setAnimacaoAtual() {
        super.setAnimacaoAtual();
        if (!estaVivo() && animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("morrendo"))) {
            setAnimacao("morrendo");
            GerenciadorDeAssets.getInstancia().getSound("morte").play();
            return;
        }
        if (tomandoDano && animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("tomandoDano"))) {
            setAnimacao("tomandoDano");
            GerenciadorDeAssets.getInstancia().getSound("danoPersonagem").play();
            return;
        }
        if (subindoEscada && animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("escalando"))) {
            setAnimacao("escalando");
            return;
        }
        if ((corpo.getLinearVelocity().x > 0.3 || corpo.getLinearVelocity().x < -0.3)
                && Math.abs(corpo.getLinearVelocity().y) < 0.01f) {
            if (animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("andando"))) {
                setAnimacao("andando");
                return;
            }
        }
        if (corpo.getLinearVelocity().y < -0.1f) {
            if (animacaoAtual != null && !animacaoAtual.equals(animacoes.getAnimacao("caindo"))) {
                setAnimacao("caindo");
                return;
            }
        }
    }

    @Override
    public void setSprite() {
        super.setSprite();
        this.sprite.setSize(2.0f, 2.0f);
        this.sprite.setColor(1, 1, 1, 1);
        this.sprite.setOrigin(0, 0);
    }

    public void acaoDePersonagem1() {
        System.out.println("Ação de Personagem 1 executada!");
        System.out.println("Posição do personagem: " + getPosicao());
    }

    public void acaoDePersonagem2() {
        System.out.println("Ação de Personagem 2 executada!");
        System.out.println("Velocidade do personagem: " + corpo.getLinearVelocity());
    }

    public void acaoUsar() {
        ItemColetavel item = inventario.usar();
        if (item != null) {
            if (item.getId().equals("fruta")) {
                ganharVida();
            }
        }
    }

    public void acaoConfirmar() {
        // TODO Auto-generated method stub
        System.out.println(this.getPosicao());
    }

    public void sairEscadaCima() {
        if (escadaAtual != null) {
            if (getPosicao().y - getAltura() / 2 > escadaAtual.getPosicao().y) {
                setColisaoPadrao();
                subindoEscada = false;
                corpo.setGravityScale(1);
                corpo.setLinearDamping(0);
                setPosicao(getPosicao().x, escadaAtual.getPosicao().y + this.getAltura() + 0.1f);
                escadaAtual.sair();
                escadaAtual = null;
                corpo.setLinearVelocity(0, 0);
            }
        }
    }

    public void sairEscada() {
        if (escadaAtual != null) {
            if (subindoEscada) {
                setColisaoPadrao();
                subindoEscada = false;
                corpo.setGravityScale(1);
                corpo.setLinearDamping(0);
                escadaAtual = null;
            }
        }
    }

    public void subirEscada(Escada escada) {
        Filter filtro = fixture.getFilterData();
        filtro.maskBits = (short) (FiltrosColisoes.TERRENO | FiltrosColisoes.ITEM_COLETAVEL | FiltrosColisoes.SENSOR);
        fixture.setFilterData(filtro);
        subindoEscada = true;
        corpo.setGravityScale(0);
        corpo.setLinearDamping(1f);
        corpo.setLinearVelocity(0, 0);
        super.setPosicao(escada.getPosicao().x + escada.getLargura() / 2, this.getPosicao().y);
        this.escadaAtual = escada;
    }

    public void serAtingido() {
        float direcao = viradoParaDireita ? -1 : 1; // Direção do empurrão
        if (cronometroInvencibilidade > 0) {
            return;
        }

        perderVida();

        cronometroInvencibilidade = 1.f;
        tomandoDano = true;

        corpo.setLinearVelocity(0, 0); // Zera a velocidade atual para o empurrão ser limpo
        corpo.setGravityScale(0);
        corpo.setLinearVelocity(direcao * 1.5f, 0f);

        Filter filtroInvencivel = fixture.getFilterData();
        filtroInvencivel.categoryBits = FiltrosColisoes.INVENCIVEL;
        filtroInvencivel.maskBits = (short) (FiltrosColisoes.TERRENO | FiltrosColisoes.ESCADA | FiltrosColisoes.SENSOR
                | FiltrosColisoes.ITEM_COLETAVEL);
        fixture.setFilterData(filtroInvencivel);
    }

    public void coletarItem(ItemColetavel item) {
        boolean ok = inventario.adicionar(item);
        if (ok)
            item.interagir();
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setColisaoPadrao() {
        Filter filtro = fixture.getFilterData();
        filtro.categoryBits = FiltrosColisoes.PERSONAGEM_JOGAVEL;
        filtro.maskBits = (short) (FiltrosColisoes.TERRENO | FiltrosColisoes.ESCADA | FiltrosColisoes.INIMIGO
                | FiltrosColisoes.ITEM_COLETAVEL | FiltrosColisoes.ATAQUE | FiltrosColisoes.ESCUDO | FiltrosColisoes.SENSOR);
        fixture.setFilterData(filtro);
    }

    @Override
    public void perderVida() {
        super.perderVida();
        if (!estaVivo()) {
            setAnimacao("morrendo");
            com.badlogic.gdx.utils.Timer.schedule(new com.badlogic.gdx.utils.Timer.Task() {
                @Override
                public void run() {
                    marcadoParaMorrer = true;
                }
            }, tempoParaMorrer);
        }
    }
}