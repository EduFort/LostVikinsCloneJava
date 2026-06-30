package game.src.componentes.externos;

import java.util.ArrayList;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.gerenciadores.GerenciadorMapa;

public class Saida extends Sensor {
    Rectangle areaSaida;
    ArrayList<PersonagemJogavel> jogadores;
    public boolean todosSairam;

    public Saida(float x, float y, World mundo) {
        super(x, y, mundo);
        setPosicao(areaSaida.getX() + areaSaida.width / 2, areaSaida.getY() + areaSaida.height / 2);
        jogadores = new ArrayList<PersonagemJogavel>();
    }

    @Override
    public float getAltura() {
        return areaSaida.height;
    }

    @Override
    public float getLargura() {
        return areaSaida.width;
    }

    @Override
    protected Shape defineFormato() {
        areaSaida = GerenciadorMapa.getInstancia().getMapaAtual().getSaida();
        PolygonShape forma = new PolygonShape();
        forma.setAsBox(areaSaida.width / 2, areaSaida.height / 2);
        return forma;
    }
    
    public void adicionarPlayer(PersonagemJogavel jogador) {
        if(!jogadores.contains(jogador)) {
            jogadores.add(jogador);
        }
        if(jogadores.size() >= 3) {
            todosSairam = true;
        }
    }

    public void retirarPlayer(PersonagemJogavel jogador) {
        jogadores.remove(jogador);
    }
}
