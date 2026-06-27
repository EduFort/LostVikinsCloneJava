package game.src.gerenciadores;

import game.src.componentes.externos.Mapa;

public class GerenciadorMapa {
    private static GerenciadorMapa instancia;
    java.util.Map<String, Mapa> mapas;
    private Mapa mapaAtual;

    private GerenciadorMapa() {
        mapas = new java.util.HashMap<>();
    }

    public static GerenciadorMapa getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorMapa();
        }
        return instancia;
    }

    public void carregaMapa(String nome){
        mapas.put(nome, new Mapa(GerenciadorDeAssets.getInstancia().getMap(nome)));
    }

    public void setMapaAtual(String nome){
        mapaAtual = mapas.get(nome);
    }

    public Mapa getMapaAtual(){
        return mapaAtual;
    }
}
