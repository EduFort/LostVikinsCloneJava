package game.src.componentes.externos;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;

import game.src.componentes.interfaces.Controlavel;
import game.src.componentes.interfaces.Movimentavel;
import game.src.componentes.objetos.ObjetoBidimensional;
import game.src.componentes.objetos.ObjetoDeJogo;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.gerenciadores.GerenciadorDeAssets;

public class CameraDeJogo extends OrthographicCamera implements ObjetoDeJogo, Controlavel, Movimentavel, Shape2D {

    private ArrayList<PersonagemJogavel> personagens;

    private int jogadorControlado;

    private float velocidade;

    private boolean trocando;
    private float passoX;
    private float passoY;

    public CameraDeJogo(float viewportWidth, float viewportHeight, ArrayList<PersonagemJogavel> personagens) {
        super(viewportWidth, viewportHeight);
        setToOrtho(false, viewportWidth, viewportHeight);
        this.personagens = personagens;
        jogadorControlado = 0;
        trocando = false;
        velocidade = 10f;
    }

    public CameraDeJogo(ArrayList<PersonagemJogavel> personagens) {
        this(16f, 12.f, personagens);
    }

    public void seguir() {
        if (personagens == null) {
            throw new NullPointerException("Array de personagens invalido");
        }
        if (personagens.isEmpty()) {
            throw new ArrayStoreException("Nenhum Personagem valido");
        }
        if ((jogadorControlado < 0) || (jogadorControlado > personagens.size() - 1)) {
            throw new IndexOutOfBoundsException(jogadorControlado);
        }
        PersonagemJogavel personagem = personagens.get(jogadorControlado);
        if (personagem.getPosicao().x < this.viewportWidth / 2) {
            if (personagem.getPosicao().y < this.viewportHeight / 2) {
                position.set(this.viewportWidth / 2, this.viewportHeight / 2, 0);
            } else {
                position.set(this.viewportWidth / 2, personagem.getPosicao().y, 0);
            }
        } else if (personagem.getPosicao().y < this.viewportHeight / 2) {
            position.set(personagem.getPosicao().x, this.viewportHeight / 2, 0);
        } else {
            position.set(personagem.getPosicao().x, personagem.getPosicao().y, 0);
        }

    }

    @Override
    public void movimentar(float multiplicador) {
        if (trocando) {
            PersonagemJogavel personagem = personagens.get(jogadorControlado);
            float deltaX = personagem.getPosicao().x - position.x;
            float deltaY = personagem.getPosicao().y - position.y;
            float passoAtualX = Math.signum(deltaX)
                    * Math.min(Math.abs(passoX * Gdx.graphics.getDeltaTime() * multiplicador), Math.abs(deltaX));
            float passoAtualY = Math.signum(deltaY)
                    * Math.min(Math.abs(passoY * Gdx.graphics.getDeltaTime() * multiplicador), Math.abs(deltaY));

            position.add(passoAtualX, passoAtualY, 0);
            if (contains(personagem)) {
                trocando = false;
            }
        }
    }

    private void calculaDistancia(int anterior) {
        PersonagemJogavel proximoPersonagem = personagens.get(jogadorControlado);

        Vector2 posicaoAnterior = this.getPosicao();
        Vector2 posicaoProximo = proximoPersonagem.getPosicao();
        if (posicaoProximo.x < this.viewportWidth / 2) {
            posicaoProximo.x = this.viewportWidth / 2;
        }
        if (posicaoProximo.y < this.viewportHeight / 2) {
            posicaoProximo.y = this.viewportHeight / 2;
        }

        double distanciaX = posicaoAnterior.x - posicaoProximo.x;
        double distanciaY = posicaoAnterior.y - posicaoProximo.y;

        double distancia = Math.sqrt(Math.pow(distanciaX, 2) + Math.pow(distanciaY, 2));

        double tempo = distancia / velocidade;

        if (tempo == 0) {
            passoX = 0;
            passoY = 0;
            return;
        }
        passoX = (float) (distanciaX / tempo * -1);
        passoY = (float) (distanciaY / tempo * -1);
    }

    public void proximoJogador() {
        int indiceInicial = jogadorControlado;
        int proximoIndice = jogadorControlado;

        do {
            if (proximoIndice < personagens.size() - 1) {
                proximoIndice++;
            } else {
                proximoIndice = 0;
            }

            PersonagemJogavel player = personagens.get(proximoIndice);
            if (player.getVidas() > 0 && player .getCorpo() != null) {
                int anterior = jogadorControlado;
                jogadorControlado = proximoIndice;
                calculaDistancia(anterior);
                GerenciadorDeAssets.getInstancia().getSound("trocaPersonagem").play();
                trocando = true;
                return;
            }
        } while (proximoIndice != indiceInicial);
    }

    private void jogadorAnterior() {
        int indiceInicial = jogadorControlado;
        int indiceAnterior = jogadorControlado;

        do {
            if (indiceAnterior > 0) {
                indiceAnterior--;
            } else {
                indiceAnterior = personagens.size() - 1;
            }

            PersonagemJogavel heroi = personagens.get(indiceAnterior);
            if (heroi.getVidas() > 0 && heroi.getCorpo() != null) {
                int posterior = jogadorControlado;
                jogadorControlado = indiceAnterior;
                calculaDistancia(posterior);
                GerenciadorDeAssets.getInstancia().getSound("trocaPersonagem").play();
                trocando = true;
                return;
            }
        } while (indiceAnterior != indiceInicial);
    }

    @Override
    public void controles() {
        if (Gdx.input.isKeyJustPressed(Keys.E)) {
            proximoJogador();
        }
        if (Gdx.input.isKeyJustPressed(Keys.Q)) {
            jogadorAnterior();
        }
    }

    @Override
    public boolean contains(Vector2 point) {
        return Math.abs(this.position.x - point.x) < 0.01f && Math.abs(this.position.y - point.y) < 0.01f;
    }

    @Override
    public boolean contains(float x, float y) {
        return Math.abs(this.position.x - x) < 0.01f && Math.abs(this.position.y - y) < 0.01f;
    }

    public boolean contains(ObjetoBidimensional objeto) {
        float objetoX = objeto.getPosicao().x;
        float objetoY = objeto.getPosicao().y;

        float margemX = 0.1f;
        if (objetoX < this.viewportWidth / 2) {
            margemX = Math.abs((objetoX - objeto.getLargura()) - (this.viewportWidth / 2));
        }

        float margemY = 0.1f;
        if (objetoY < this.viewportHeight / 2) {
            margemY = Math.abs((objetoY - objeto.getAltura()) - (this.viewportHeight / 2));
        }

        return (Math.abs(this.position.x - objetoX) < margemX) && (Math.abs(this.position.y - objetoY) < margemY);
    }

    @Override
    public Vector2 getPosicao() {
        return new Vector2(position.x, position.y);
    }

    public int getJogadorControlado() {
        return jogadorControlado;
    }

    public boolean isTrocando() {
        return trocando;
    }

    @Override
    public void dispose() {
        for (PersonagemJogavel personagem : personagens) {
            personagem.dispose();
        }
    }
}