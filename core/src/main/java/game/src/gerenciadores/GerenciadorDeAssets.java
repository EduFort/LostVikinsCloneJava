package game.src.gerenciadores;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;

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
        super.load(nome + ".png", Texture.class);
    }

    public void loadMap(String nome) {
        if(super.getLoader(TiledMap.class) == null){
            super.setLoader(TiledMap.class, new TmxMapLoader());
        }
        super.load(nome + ".tmx", TiledMap.class);
    }
    
    public void loadMusic(String nome){
        super.load(nome+".mp3",Music.class);
    }

    public void loadSound(String nome){
        super.load(nome+".wav", Sound.class);
    }

    public Texture getTexture(String nome) {
        return super.get(nome + ".png", Texture.class);
    }

    public TiledMap getMap(String nome) {
        return super.get(nome + ".tmx", TiledMap.class);
    }

    public Music getMusic(String nome){
        return super.get(nome+ ".mp3", Music.class);
    }

    public Sound getSound(String nome){
        return super.get(nome+ ".wav", Sound.class);
    }

    public void dispose(){
        super.dispose();
    }
}
