package game.src.componentes.interfaces;

import game.src.componentes.objetos.personagens.PersonagemJogavel;

public interface Clicavel {
    public void clicar(PersonagemJogavel personagem, int tecla);
}