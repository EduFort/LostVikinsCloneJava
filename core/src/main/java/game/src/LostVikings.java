package game.src;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.externos.CameraDeJogo;
import game.src.componentes.externos.Saida;
import game.src.componentes.externos.hud.InterfaceDeUsuario;
import game.src.componentes.externos.telas.Tela;
import game.src.componentes.externos.telas.TelaFinal;
import game.src.componentes.externos.telas.TelaInicial;
import game.src.componentes.interfaces.Desenhavel;
import game.src.componentes.interfaces.Sumivel;
import game.src.componentes.objetos.ObjetoDeJogo;
import game.src.componentes.objetos.Projetil;
import game.src.componentes.objetos.interativos.Escada;
import game.src.componentes.objetos.interativos.ItemColetavel;
import game.src.componentes.objetos.personagens.Personagem;
import game.src.componentes.objetos.personagens.PersonagemAtaque;
import game.src.componentes.objetos.personagens.PersonagemEscudo;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.componentes.objetos.personagens.PersonagemSalto;
import game.src.componentes.objetos.personagens.inimigos.Inimigo;
import game.src.componentes.objetos.personagens.inimigos.Mumia;
import game.src.componentes.objetos.terrenos.Plataforma;
import game.src.componentes.objetos.terrenos.Terreno;
import game.src.gerenciadores.GerenciadorDeAssets;
import game.src.gerenciadores.GerenciadorInterativos;
import game.src.gerenciadores.GerenciadorMapa;
import game.src.gerenciadores.escutadores.EscutadorContatos;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class LostVikings extends ApplicationAdapter {
    private World mundo;

    private SpriteBatch batch;
    private CameraDeJogo camera;
    private InterfaceDeUsuario hud;
    private ArrayList<PersonagemJogavel> personagensJogaveis;
    private ArrayList<Tela> telas;
    private ArrayList<Inimigo> inimigos;
    private ArrayList<Personagem> personagens;
    private ArrayList<Terreno> terrenos;
    private ArrayList<Escada> escadas;
    private ArrayList<Desenhavel> desenhaveis;
    private Saida saida;
    private ArrayList<Sumivel> sumiveis;

    private ArrayList<ObjetoDeJogo> objetosDeJogo;
    private ArrayList<ItemColetavel> itens;

    private String mapaAtual;

    Box2DDebugRenderer debugRenderer;

    Music somDeFundo;

    private EstadoJogo estadoAtual = EstadoJogo.INICIO;

    private enum EstadoJogo {
        INICIO, JOGANDO, FINAL
    }


    @Override
    public void create() {
        mapaAtual = "mapa";
        batch = new SpriteBatch();
        carregaRecursos();
        telas = new ArrayList<Tela>();
        telas.add(new TelaInicial(batch));
        telas.add(new TelaFinal(batch));
        debugRenderer = new Box2DDebugRenderer();
    }

    private void iniciarGameplay(String nomeMapa) {
        mundo = new World(new Vector2(0, -10), true);
        mundo.setContactListener(new EscutadorContatos());
        personagensJogaveis = new ArrayList<PersonagemJogavel>();
        inimigos = new ArrayList<Inimigo>();
        personagens = new ArrayList<Personagem>();
        objetosDeJogo = new ArrayList<ObjetoDeJogo>();
        desenhaveis = new ArrayList<Desenhavel>();
        itens = new ArrayList<ItemColetavel>();
        sumiveis = new ArrayList<Sumivel>();

        GerenciadorMapa.getInstancia().carregaMapa(nomeMapa);
        GerenciadorMapa.getInstancia().setMapaAtual(nomeMapa);
        escadas = GerenciadorMapa.getInstancia().getMapaAtual().criaEscadas(mundo);

        personagensJogaveis.add(new PersonagemSalto(2, 4, 3, "Erik", mundo));
        personagensJogaveis.add(new PersonagemAtaque(27.5f, 21.5f, 3, "Baleog", mundo));
        personagensJogaveis.add(new PersonagemEscudo(4.0f, 22.5f, 3, "Olaf", mundo));

        itens.add(new ItemColetavel(10f, 5f, mundo, "fruta"));
        inimigos.add(new Mumia(1, "Mumia", mundo));

        personagens.addAll(personagensJogaveis);
        personagens.addAll(inimigos);

        terrenos = new ArrayList<Terreno>();
        terrenos.add(new Plataforma(0, 0, mundo));

        objetosDeJogo.addAll(personagens);
        objetosDeJogo.addAll(terrenos);
        objetosDeJogo.addAll(itens);

        desenhaveis.addAll(personagens);
        desenhaveis.addAll(itens);
        sumiveis.addAll(personagens);
        sumiveis.addAll(itens);

        batch = new SpriteBatch();
        camera = new CameraDeJogo(personagensJogaveis);

        hud = new InterfaceDeUsuario(batch);

        for (Escada escada : escadas) {
            GerenciadorInterativos.getInstancia().adicionarEscada(escada);
        }

        somDeFundo = GerenciadorDeAssets.getInstancia().getMusic("MusicaDeFundo");
        somDeFundo.setLooping(true);
        somDeFundo.setVolume(0.3f);
        somDeFundo.play();

        saida = new Saida(0f, 0f, mundo);

        estadoAtual = EstadoJogo.JOGANDO;

    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.3843f, 0.1882f, 0.6902f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (estadoAtual == EstadoJogo.INICIO) {
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
                iniciarGameplay("mapa");
            }
            telas.get(0).desenhar(Gdx.graphics.getDeltaTime());

        } else if (estadoAtual == EstadoJogo.JOGANDO) {
            gameplay();
            if(saida.todosSairam) {
                mapaAtual = "fase1";
                estadoAtual = EstadoJogo.FINAL;
            }
        } else if (estadoAtual == EstadoJogo.FINAL) {
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
                reiniciarGameplay();
            }
            telas.get(1).desenhar(Gdx.graphics.getDeltaTime());

        }
    }

    public void gameplay() {
        if (!camera.isTrocando()) {
            PersonagemJogavel vikingAtual = personagensJogaveis.get(camera.getJogadorControlado());
            if (vikingAtual.getVidas() > 0 && vikingAtual.getCorpo() != null) {
                camera.seguir();
                vikingAtual.controles();
            } else {
                camera.proximoJogador();
            }
        } else {
            camera.movimentar(1);
        }
        camera.controles();

        for (Personagem personagem : personagens) {
            if (personagem.getVidas() > 0) {
                personagem.atualizar();
            }
        }

        mundo.step(1 / 60f, 6, 2);

        for (Sumivel s : sumiveis) {
            if (s.estaMarcadoParaSumir()) {
                s.sumir(mundo);
            }
        }

        for (PersonagemJogavel p : personagensJogaveis) {
            if (p instanceof PersonagemAtaque) {
                PersonagemAtaque baleog = (PersonagemAtaque) p;

                if (baleog.deveDispararProjetil()) {
                    Projetil flecha = new Projetil(
                            baleog.getCorpo().getPosition().x,
                            baleog.getCorpo().getPosition().y,
                            baleog.isViradoParaDireita(),
                            "flecha", mundo, 15f, true);

                    objetosDeJogo.add(flecha);
                    sumiveis.add(flecha);
                    desenhaveis.add(flecha);
                    baleog.resetarDisparo();
                }
            }
        }

        boolean temAlguemVivo = false;
        for (PersonagemJogavel p : personagensJogaveis) {
            if (p.getVidas() > 0 && p.getCorpo() != null) {
                temAlguemVivo = true;
                break;
            }
        }
        if (!temAlguemVivo) {
            estadoAtual = EstadoJogo.FINAL;
        }

        camera.update();

        for (int i = 0; i < personagens.size(); i++) {
            hud.atualizarVidaDisponivel(i, personagens.get(i).getVidas());
        }
        for (int i = 0; i < personagensJogaveis.size(); i++) {
            hud.atualizarItensInventario(i, personagensJogaveis.get(i).getInventario().getTextures());
        }

        GerenciadorMapa.getInstancia().getMapaAtual().setCamera(camera);
        GerenciadorMapa.getInstancia().getMapaAtual().renderizar();

        batch.setProjectionMatrix(camera.combined);
        debugRenderer.render(mundo, camera.combined);

        batch.begin();

        for (Desenhavel d : desenhaveis) {
            if (!d.estaMarcadoParaSumir()) {
                d.desenhar(batch);
            }
        }

        batch.end();

        hud.desenhar(Gdx.graphics.getDeltaTime());

    }

    public void reiniciarGameplay() {
        if (somDeFundo != null) {
            somDeFundo.stop();
        }
        if (mundo != null) {
            mundo.dispose();
        }

        GerenciadorInterativos.getInstancia().getEscadas().clear();
        iniciarGameplay(mapaAtual);
    }

    @Override
    public void resize(int width, int height) {
        if (hud != null) {
            hud.redimensionar(width, height);
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        if (mundo != null) {
            mundo.dispose();
        }
        if (debugRenderer != null) {
            debugRenderer.dispose();
        }
        for (ObjetoDeJogo objeto : objetosDeJogo) {
            objeto.dispose();
        }
        GerenciadorDeAssets.getInstancia().dispose();
        camera.dispose();
        hud.dispose();
    }

    private void carregaRecursos() {
        GerenciadorDeAssets.getInstancia().loadMap("mapa");
        GerenciadorDeAssets.getInstancia().loadMap("fase1");
        GerenciadorDeAssets.getInstancia().loadTexture("Erik");
        GerenciadorDeAssets.getInstancia().loadTexture("Baleog");
        GerenciadorDeAssets.getInstancia().loadTexture("Olaf");
        GerenciadorDeAssets.getInstancia().loadTexture("Mumia");
        GerenciadorDeAssets.getInstancia().loadTexture("HUD");
        GerenciadorDeAssets.getInstancia().loadTexture("Fundo");
        GerenciadorDeAssets.getInstancia().loadTexture("final");
        GerenciadorDeAssets.getInstancia().loadTexture("fruta");
        GerenciadorDeAssets.getInstancia().loadTexture("flecha");
        carregaSons();
        GerenciadorDeAssets.getInstancia().finishLoading();
    }

    private void carregaSons() {
        GerenciadorDeAssets.getInstancia().loadMusic("MusicaDeFundo");
        GerenciadorDeAssets.getInstancia().loadSound("acertoNoInimigo");
        GerenciadorDeAssets.getInstancia().loadSound("bolaDeFogo");
        GerenciadorDeAssets.getInstancia().loadSound("danoPersonagem");
        GerenciadorDeAssets.getInstancia().loadSound("escadas");
        GerenciadorDeAssets.getInstancia().loadSound("escudo");
        GerenciadorDeAssets.getInstancia().loadSound("espada");
        GerenciadorDeAssets.getInstancia().loadSound("flecha");
        GerenciadorDeAssets.getInstancia().loadSound("item");
        GerenciadorDeAssets.getInstancia().loadSound("morte");
        GerenciadorDeAssets.getInstancia().loadSound("porta");
        GerenciadorDeAssets.getInstancia().loadSound("pulo");
        GerenciadorDeAssets.getInstancia().loadSound("queda");
        GerenciadorDeAssets.getInstancia().loadSound("quedaAlta");
        GerenciadorDeAssets.getInstancia().loadSound("trocaPersonagem");
    }
}