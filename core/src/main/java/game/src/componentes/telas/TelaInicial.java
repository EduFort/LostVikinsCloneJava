package game.src.componentes.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import game.src.gerenciadores.GerenciadorDeAssets;

public class TelaInicial {
    private SpriteBatch batch;
    private Texture fundo;
    private BitmapFont fonteTitulo;
    private BitmapFont fonteInstrucao;
    private GlyphLayout layout;

    public TelaInicial(SpriteBatch batch) {
        this.batch = batch;
        this.fundo = GerenciadorDeAssets.getInstancia().getTexture("Fundo");
        this.layout = new GlyphLayout();

        this.fonteTitulo = new BitmapFont(Gdx.files.internal("KarenBook.fnt"));
        fonteTitulo.setColor(Color.valueOf("D1B062"));
        this.fonteTitulo.getData().setScale(2.0f);

        this.fonteInstrucao = new BitmapFont(Gdx.files.internal("KarenBook.fnt"));
        fonteInstrucao.setColor(Color.valueOf("D1B062"));
        this.fonteInstrucao.getData().setScale(1.0f);
    }

    public void desenhar(float delta) {
        batch.begin();
        batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        String titulo = "THE LOST VIKINGS\n (Better Version)";
        layout.setText(fonteTitulo, titulo);
        fonteTitulo.draw(batch, titulo, (Gdx.graphics.getWidth() / 2f)-layout.width/2f, Gdx.graphics.getHeight() - 100);

        String instrucao = "PRESS ENTER TO START";
        layout.setText(fonteInstrucao, instrucao);
        fonteInstrucao.draw(batch, instrucao, (Gdx.graphics.getWidth() / 2f) - layout.width/2f, Gdx.graphics.getHeight() - 300);

        batch.end();
    }

    public void dispose() {
        fonteTitulo.dispose();
        fonteInstrucao .dispose();
    }
}