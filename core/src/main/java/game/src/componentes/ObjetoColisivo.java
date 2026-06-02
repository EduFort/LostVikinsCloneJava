package game.src.componentes;


public class ObjetoColisivo extends ObjetoDeJogo{

    public ObjetoColisivo(float x, float y) {
        super(x, y);
    }
    
    public boolean contains(ObjetoColisivo objeto){
        if(super.contains(objeto.getX(), objeto.getY())){
            return true;
        }
        return false;
    }
}

/* Regras:

    Não pode sair do mapa.
    Não pode estar dentro de outro objeto.

*/
