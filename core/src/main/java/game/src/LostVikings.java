package game.src;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import game.src.componentes.*;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class LostVikings extends ApplicationAdapter {
    PersonagemJogavel personagem1;
    SpriteBatch batch;
    OrthographicCamera camera;

    @Override
    public void create() {
        personagem1 = new PersonagemAtaque(100, 100, 3, "Vikings.png");
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void render() {
        //Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();

		batch.setProjectionMatrix(camera.combined);

		batch.begin();

        personagem1.draw(batch);
        batch.end();

        personagem1.controles();
        
    }
}