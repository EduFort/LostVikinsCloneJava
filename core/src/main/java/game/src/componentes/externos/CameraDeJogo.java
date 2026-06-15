package game.src.componentes.externos;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.OrthographicCamera;

import game.src.componentes.Antigos.objetosAntigos.personagens.PersonagemJogavel;
import game.src.componentes.interfaces.Controlavel;

public class CameraDeJogo extends OrthographicCamera implements Controlavel {
    
    private ArrayList<PersonagemJogavel> personagens;

    private int jogadorControlado;

    private float velocidade;

    private boolean trocando;

    public CameraDeJogo(float viewportWidth, float viewportHeight, ArrayList<PersonagemJogavel> personagens) {
        super(viewportWidth, viewportHeight);
        setToOrtho(false, 800, 480);
        this.personagens = personagens;
        jogadorControlado = 0;
        trocando = false;
        velocidade = 100;
    }

    public CameraDeJogo(ArrayList<PersonagemJogavel> personagens) {
        this(800, 480, personagens);
    }

    public void seguir(){
        if(personagens == null){
            throw new NullPointerException("Array de personagens invalido");
        }
        if(personagens.isEmpty()){
            throw new ArrayStoreException("Nenhum Personagem valido");
        }
        if((jogadorControlado < 0) || (jogadorControlado > personagens.size())){
            throw new IndexOutOfBoundsException(jogadorControlado);
        }
        PersonagemJogavel personagem = personagens.get(jogadorControlado);
        position.set(personagem.getX() + personagem.getWidth() / 2, personagem.getY() + personagem.getHeight() / 2, 0);
    }

    private void irParaPersonagem(int anterior){
        PersonagemJogavel personagemAnterior = personagens.get(anterior);
        PersonagemJogavel proximoPersonagem = personagens.get(jogadorControlado);

        double distanciaX = personagemAnterior.getX() - proximoPersonagem.getX();
        double distanciaY = personagemAnterior.getOriginY() - proximoPersonagem.getY();

        double distancia = Math.sqrt(Math.pow(distanciaX, 2) + Math.pow(distanciaY, 2));

        double tempo = distancia / velocidade;

        double passoX = distanciaX / tempo * Gdx.graphics.getDeltaTime();
        double passoY = distanciaY / tempo * Gdx.graphics.getDeltaTime();
    }

    private void proximoJogador(){
        if(jogadorControlado < personagens.size()-1){
            jogadorControlado++;
        }else{
            jogadorControlado = 0;
        }
    }

    private void jogadorAnterior(){
        if(jogadorControlado > 0){
            jogadorControlado --;
        }else{
            jogadorControlado = personagens.size()-1;
        }
    }
    
    @Override
    public void controles(){
        if (Gdx.input.isKeyJustPressed(Keys.E)) {
            proximoJogador();
        }
        if (Gdx.input.isKeyJustPressed(Keys.Q)) {
            jogadorAnterior();
        }
    }

    public int getJogadorControlado() {
        return jogadorControlado;
    }

    public boolean isTrocando() {
        return trocando;
    }
}