package game.src.componentes.externos.hud;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class InterfaceDeUsuario implements Disposable {
    public Stage stage;
    private Viewport viewport;
    private CardPlayer[] cards;
    private Table table;

    public InterfaceDeUsuario(SpriteBatch sb) {
        this.viewport = new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), new OrthographicCamera());
        this.stage = new Stage(viewport, sb);

        this.table = new Table();
        this.table.top().left().padLeft(32);
        this.table.setFillParent(true);

        this.cards = new CardPlayer[3];

        this.cards[0] = new CardPlayer(3, 0, "Erik");
        this.cards[1] = new CardPlayer(3, 1, "Baleog");
        this.cards[2] = new CardPlayer(3, 1, "Olaf");

        this.table.add(cards[0]);
        this.table.add(cards[1]);
        this.table.add(cards[2]);

        this.stage.addActor(table);
    }

    public void atualizarItensInventario(int indexViking, ArrayList<Texture> texturas) {
        if (indexViking >= 0 && indexViking < cards.length && cards[indexViking] != null) {
            cards[indexViking].atualizarItens(texturas);
        }
    }

    public void atualizarVidaDisponivel(int indexViking, int novasVidas) {
        if (indexViking >= 0 && indexViking < cards.length && cards[indexViking] != null) {
            cards[indexViking].atualizarVidas(novasVidas);
        }
    }

    public void redimensionar(int largura, int altura) {
        viewport.update(largura, altura, true);
    }

    public void desenhar(float delta) {
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}