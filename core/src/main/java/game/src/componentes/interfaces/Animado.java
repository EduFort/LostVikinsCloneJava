package game.src.componentes.interfaces;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface Animado extends Desenhavel {
    public void setAnimacao(String nome);
    public void configurarAnimacoes();
    public void desenhar(SpriteBatch batch, float tempoDeEstado);
}
