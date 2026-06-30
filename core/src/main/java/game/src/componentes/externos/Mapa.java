package game.src.componentes.externos;

import java.util.ArrayList;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PolylineMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Polyline;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.objetos.interativos.Escada;

public class Mapa {

    private TiledMap mapa;
    private OrthogonalTiledMapRenderer renderizador;
    private java.util.Map<String, Vector2> spawns;

    public Mapa(TiledMap mapa) {
        this.mapa = mapa;
        this.renderizador = new OrthogonalTiledMapRenderer(mapa, 1 / 16f);
        this.spawns = new java.util.HashMap<String, Vector2>();
        leSpawns();
    }

    public void setCamera(CameraDeJogo camera) {
        this.renderizador.setView(camera);
    }

    public void renderizar() {
        this.renderizador.render();
    }

    private void leSpawns() {
        MapLayer layer = this.mapa.getLayers().get("Spawns");
        for (MapObject objeto : layer.getObjects()) {
            if (objeto instanceof RectangleMapObject) {
                RectangleMapObject retanguloObjeto = (RectangleMapObject) objeto;
                Vector2 posicao = new Vector2();
                posicao = retanguloObjeto.getRectangle().getCenter(posicao);
                posicao.scl(1 / 16f);
                posicao.x += 0.5f;
                posicao.y += 0.5f;
                spawns.put(objeto.getName().trim(), posicao);
            }
        }
    }

    public Vector2 getSpawn(String nome) {
        return spawns.get(nome);
    }

    public Rectangle getSaida() {
        MapLayer layer = this.mapa.getLayers().get("Sensores");
        MapObjects objetos = layer.getObjects();
        for (MapObject objeto : objetos) {
            if (objeto.getName().equals("Saida")) {
                if (objeto instanceof RectangleMapObject) {
                    System.out.println("Saida encontrada no mapa!");
                    RectangleMapObject retanguloObjeto = (RectangleMapObject) objeto;
                    PolygonShape forma = new PolygonShape();
                    Vector2 posicao = new Vector2();
                    retanguloObjeto.getRectangle().getPosition(posicao);
                    posicao.scl(1 / 16f);
                    float largura = retanguloObjeto.getRectangle().getWidth() / 16f;
                    float altura = retanguloObjeto.getRectangle().getHeight() / 16f;
                    return new Rectangle(posicao.x, posicao.y, largura, altura);
                } else {
                    throw new IllegalStateException(
                            "As configuracoes do mapa estao erradas. Nao foi possivel converter a saida em um formato.");
                }
            }
        }
        return null;
    }

    public Shape getFormatoColisao() {
        MapLayer layer = this.mapa.getLayers().get("Colisoes");
        MapObjects objetos = layer.getObjects();
        for (MapObject objeto : objetos) {
            if (objeto.getName().equals("ColisoesMapa")) {
                if (objeto instanceof PolylineMapObject) {
                    PolylineMapObject mapPolyline = (PolylineMapObject) objeto;
                    Polyline polyne = mapPolyline.getPolyline();

                    float[] verticesOriginais = polyne.getVertices();

                    float[] vertices = java.util.Arrays.copyOf(verticesOriginais, verticesOriginais.length);

                    for (int i = 0; i < vertices.length; i++) {
                        vertices[i] = vertices[i] / 16f;
                    }
                    ChainShape formato = new ChainShape();
                    formato.createChain(vertices);
                    return formato;
                } else {
                    throw new IllegalStateException(
                            "As configuracoes do mapa estao erradas. Nao foi possivel converter as colisoes em um formato.");
                }
            }
        }
        return null;
    }

    public ArrayList<Escada> criaEscadas(World mundo) {
        MapLayer layer = this.mapa.getLayers().get("Escadas");
        MapObjects objetos = layer.getObjects();
        ArrayList<Escada> escadas = new ArrayList<Escada>();
        for (MapObject objeto : objetos) {
            if (objeto instanceof RectangleMapObject) {
                RectangleMapObject retanguloObjeto = (RectangleMapObject) objeto;
                Vector2 posicao = new Vector2();
                retanguloObjeto.getRectangle().getPosition(posicao);
                posicao.scl(1 / 16f);
                float altura = retanguloObjeto.getRectangle().getHeight() / 16f;
                posicao.y += altura;
                escadas.add(new Escada(posicao, altura, mundo));
            }
        }
        return escadas;
    }
}