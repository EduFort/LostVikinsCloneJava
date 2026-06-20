package game.src;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.externos.CameraDeJogo;
import game.src.componentes.objetos.personagens.Personagem;
import game.src.componentes.objetos.personagens.PersonagemAtaque;
import game.src.componentes.objetos.personagens.PersonagemEscudo;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.componentes.objetos.personagens.PersonagemSalto;
import game.src.componentes.objetos.terrenos.Plataforma;
import game.src.componentes.objetos.terrenos.Terreno;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class LostVikings extends ApplicationAdapter {
    private World mundo;

    private SpriteBatch batch;
    private CameraDeJogo camera;
    private ArrayList<PersonagemJogavel> personagens;
    private ArrayList<Terreno> terrenos;

    @Override
    public void create() {
        mundo = new World(new Vector2(0, -10), true);
        personagens = new ArrayList<PersonagemJogavel>();
        personagens.add(new PersonagemSalto(0, 0, 3, "assets/Erik.gif", mundo));
        personagens.add(new PersonagemAtaque(-2.f, 0, 3, "assets/Baelog.gif", mundo));
        personagens.add(new PersonagemEscudo(-4.f, 0, 3, "assets/Olaf.gif", mundo));

        terrenos = new ArrayList<Terreno>();
        terrenos.add(new Plataforma(0, -2, mundo));
        batch = new SpriteBatch();
        camera = new CameraDeJogo(personagens);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.3843f, 0.1882f, 0.6902f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();

        Box2DDebugRenderer debugRenderer = new Box2DDebugRenderer();

        debugRenderer.render(mundo, camera.combined);

        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        for (Personagem personagem : personagens) {
            personagem.desenhar(batch);
        }
        batch.end();

        if (!camera.isTrocando()) {
            camera.seguir();
            personagens.get(camera.getJogadorControlado()).controles();
        }else{
            camera.movimentar(1);
        }

        camera.controles();

        mundo.step(1 / 60f, 6, 2);
    }
}