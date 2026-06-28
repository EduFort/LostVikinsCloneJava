package game.src.gerenciadores;

import java.util.ArrayList;

import game.src.componentes.objetos.personagens.Personagem;

public class GerenciadorPersonagens {
    ArrayList<Personagem> personagens;

    private static GerenciadorPersonagens instancia;

    private GerenciadorPersonagens() {
        personagens = new ArrayList<Personagem>();
    }

    public static GerenciadorPersonagens getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorPersonagens();
        }
        return instancia;
    }

    public void adicionarPersonagem(Personagem personagem) {
        personagens.add(personagem);
    }

    public void removerPersonagem(Personagem personagem) {
        personagens.remove(personagem);
    }

    public ArrayList<Personagem> getPersonagens() {
        return personagens;
    }
}
