package game.src.componentes.externos.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Tela {
    protected SpriteBatch batch;
    protected Texture fundo;
    protected GlyphLayout layout;

    public Tela(SpriteBatch batch) {
        this.batch = batch;
        this.layout = new GlyphLayout();
    }

    public void desenhar(float delta) {
        batch.begin();
        batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public void dispose() {
    }
}