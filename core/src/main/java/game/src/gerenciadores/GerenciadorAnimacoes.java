package game.src.gerenciadores;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class GerenciadorAnimacoes {
    private Map<String, Animation<TextureRegion>> animacoes;

    private Texture textura;

    public GerenciadorAnimacoes(String textura) {
        this.textura = GerenciadorDeAssets.getInstancia().getTexture(textura);
        animacoes = new HashMap<String, Animation<TextureRegion>>();
    }

    public void adicionarAnimacao(String nome, int comecoX, int começoY, int numeroQuadros, float duracao) {
        TextureRegion regiao = new TextureRegion(textura, comecoX, começoY, numeroQuadros * 32, 32);
        TextureRegion[] quadros = regiao.split(regiao.getRegionWidth() / numeroQuadros, 32)[0];
        Animation<TextureRegion> animacao = new Animation<TextureRegion>(duracao, quadros);
        animacoes.put(nome, animacao);
    }

    public void adicionarAnimacao(String nome, int comecoX, int começoY, int numeroQuadros, int largura, float duracao) {
        TextureRegion regiao = new TextureRegion(textura, comecoX, começoY, largura, 32);
        TextureRegion[] quadros = regiao.split(regiao.getRegionWidth() / numeroQuadros, 32)[0];
        Animation<TextureRegion> animacao = new Animation<TextureRegion>(duracao, quadros);
        animacoes.put(nome, animacao);
    }

    public Animation<TextureRegion> getAnimacao(String nome) {
        return animacoes.get(nome);
    }
}
