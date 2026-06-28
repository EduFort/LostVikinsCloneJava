package game.src.componentes.objetos.personagens.inimigos;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

public class Mumia extends Inimigo {

    private Vector2 origem;
    private Vector2 destino; 

    public Mumia(int vidas, String sprite, World mundo) {
        super(vidas, sprite, mundo);
        origem = this.getPosicao();
        destino = new Vector2(origem.x + 4f, origem.y);
    }

    @Override
    public void setSprite() {
        super.setSprite();
    }

    @Override
    public void configurarAnimacoes() {
        animacoes.adicionarAnimacao("parado", 0, 0, 1, 8f);
        animacoes.adicionarAnimacao("andando", 0, 0, 12, 427, 0.5f);
    }

    @Override
    public void atualizar() {
        super.atualizar();
        if (this.getPosicao().x >= destino.x && viradoParaDireita) {
            viradoParaDireita = !viradoParaDireita;
            origem = this.getPosicao();
            destino = new Vector2(origem.x - 4f, origem.y);
        }else if (this.getPosicao().x <= destino.x && !viradoParaDireita) {
            viradoParaDireita = !viradoParaDireita;
            origem = this.getPosicao();
            destino = new Vector2(origem.x + 4f, origem.y);
        }

        float multiplicadorDeDirecao = viradoParaDireita ? 1f : -1f;
        movimentar(multiplicadorDeDirecao);
    }

}