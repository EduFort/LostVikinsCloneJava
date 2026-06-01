package game.src.componentes;

import com.badlogic.gdx.math.Vector2;

public class ObjetoColisivo extends ObjetoDeJogo{

    public ObjetoColisivo(Vector2 posicao) {
        super(posicao);
    }

    public ObjetoColisivo(float x, float y) {
        super(x, y);
    }
    
    public boolean contains(ObjetoColisivo objeto){
        if(super.contains(objeto.getPosicao())){
            return true;
        }
        return false;
    }
}

/* Regras:

    Não pode sair do mapa.
    Não pode estar dentro de outro objeto.

*/
