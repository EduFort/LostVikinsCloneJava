package game.src;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import game.src.componentes.Antigos.objetosAntigos.personagens.Personagem;
import game.src.componentes.Antigos.objetosAntigos.personagens.PersonagemAtaque;
import game.src.componentes.Antigos.objetosAntigos.personagens.PersonagemEscudo;
import game.src.componentes.Antigos.objetosAntigos.personagens.PersonagemJogavel;
import game.src.componentes.Antigos.objetosAntigos.personagens.PersonagemSalto;
import game.src.componentes.externos.CameraDeJogo;

import com.badlogic.gdx.graphics.GL20;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class LostVikings extends ApplicationAdapter {
    private SpriteBatch batch;
    private CameraDeJogo camera;
    private ArrayList<PersonagemJogavel> personagens;

    @Override
    public void create() {
        personagens = new ArrayList<PersonagemJogavel>();
        personagens.add(new PersonagemSalto(400, 0, 3, "assets/Erik.gif"));
        personagens.add(new PersonagemAtaque(200, 0, 3, "assets/Baelog.gif"));
        personagens.add(new PersonagemEscudo(0, 0, 3, "assets/Olaf.gif"));
        batch = new SpriteBatch();
        camera = new CameraDeJogo(personagens);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.3843f, 0.1882f, 0.6902f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();
        

		batch.setProjectionMatrix(camera.combined);

		batch.begin();

        for (Personagem personagem : personagens) {
            personagem.draw(batch);
        }
        batch.end();

        camera.seguir();
        camera.controles();
        personagens.get(camera.getJogadorControlado()).controles();
    }
}