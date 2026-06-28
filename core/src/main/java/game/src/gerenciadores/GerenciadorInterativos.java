package game.src.gerenciadores;

import java.util.ArrayList;

import game.src.componentes.interfaces.Clicavel;
import game.src.componentes.interfaces.Interagivel;
import game.src.componentes.objetos.interativos.Escada;

public class GerenciadorInterativos {
    private ArrayList<Clicavel> clicaveis;
    private ArrayList<Interagivel> interagiveis;
    private ArrayList<Escada> escadas;

    private static GerenciadorInterativos instancia;

    private GerenciadorInterativos() {
        clicaveis = new ArrayList<Clicavel>();
        interagiveis = new ArrayList<Interagivel>();
        escadas = new ArrayList<Escada>();
    }

    public static GerenciadorInterativos getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorInterativos();
        }
        return instancia;
    }

    public void adicionarClicavel(Clicavel clicavel) {
        clicaveis.add(clicavel);
    }

    public void adicionarInteragivel(Interagivel interagivel) {
        interagiveis.add(interagivel);
    }

    public void adicionarEscada(Escada escada) {
        escadas.add(escada);
    }

    public ArrayList<Clicavel> getClicaveis() {
        return clicaveis;
    }

    public ArrayList<Interagivel> getInteragiveis() {
        return interagiveis;
    }

    public ArrayList<Escada> getEscadas() {
        return escadas;
    }
}
