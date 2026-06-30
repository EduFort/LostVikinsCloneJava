package game.src.componentes.externos;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.gerenciadores.GerenciadorMapa;

public class Saida extends Sensor {
    Rectangle areaSaida;
    private int numeroPlayers;

    public Saida(float x, float y, World mundo) {
        super(x, y, mundo);
        setPosicao(areaSaida.getX(), areaSaida.getY());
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
    
    public void adicionarPlayer() {
        numeroPlayers++;
        if(numeroPlayers == 3) {
            //GerenciadorMapa.getInstancia().getMapaAtual().proximoMapa();
            System.out.println("Todos os players chegaram na saída! Próximo mapa!");
        }
    }
}
