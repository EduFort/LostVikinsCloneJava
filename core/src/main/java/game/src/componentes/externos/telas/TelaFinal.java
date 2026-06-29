package game.src.componentes.externos.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import game.src.gerenciadores.GerenciadorDeAssets;

public class TelaFinal extends Tela {
    protected BitmapFont fonte;

    public TelaFinal(SpriteBatch batch) {
        super(batch);
        this.fundo = GerenciadorDeAssets.getInstancia().getTexture("final");

        this.fonte = new BitmapFont(Gdx.files.internal("KarenBook.fnt"));
        fonte.setColor(Color.valueOf("fde600"));
        this.fonte.getData().setScale(1.0f);
    }

    public void desenhar(float delta) {
        super.desenhar(delta);
        String instrucao = "PRESS ENTER TO RESTART";
        layout.setText(fonte, instrucao);
        fonte.draw(batch, instrucao, (Gdx.graphics.getWidth() / 2f) - layout.width/2f, Gdx.graphics.getHeight() - 400);

        batch.end();
    }

    public void dispose() {
        fonte.dispose();
    }
}