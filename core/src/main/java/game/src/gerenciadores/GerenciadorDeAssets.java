package game.src.gerenciadores;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;

public class GerenciadorDeAssets extends AssetManager{

    private static GerenciadorDeAssets instancia;

    GerenciadorDeAssets(){
        super();
    }

    public static GerenciadorDeAssets getInstancia(){
        if(instancia == null){
            instancia = new GerenciadorDeAssets();
        }
        return instancia;
    }

    public void loadTexture(String nome) {
        super.load("assets/" + nome + ".png", Texture.class);
    }

    public Texture getTexture(String nome) {
        return super.get("assets/" + nome + ".png", Texture.class);
    }

    public void dispose(){
        super.dispose();
    }
}
