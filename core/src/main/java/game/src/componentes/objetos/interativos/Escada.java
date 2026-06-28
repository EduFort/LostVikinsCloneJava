package game.src.componentes.objetos.interativos;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import game.src.componentes.interfaces.Clicavel;
import game.src.componentes.objetos.ObjetoBidimensional;
import game.src.componentes.objetos.ObjetoColisivo;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.gerenciadores.FiltrosColisoes;

public class Escada extends ObjetoColisivo implements Clicavel, Shape2D {

    float largura;
    float altura;

    public Escada(Vector2 inicio, float altura, World mundo) {
        super(inicio, mundo);
        this.altura = altura;
        this.largura = 2f;
    }

    @Override
    public void clicar(PersonagemJogavel personagem, int tecla) {
        if (contains(personagem)) {
            Fixture fixture = corpo.getFixtureList().first();
            Filter filtro = fixture.getFilterData();
            filtro.categoryBits = FiltrosColisoes.PERSONAGEM_JOGAVEL;
            fixture.setFilterData(filtro);
            personagem.subirEscada(this);
        }
    }

    public void sair() {
        Fixture fixture = corpo.getFixtureList().first();
        Filter filtro = fixture.getFilterData();
        filtro.categoryBits = FiltrosColisoes.TERRENO;
        fixture.setFilterData(filtro);
    }

    @Override
    public float getLargura() {
        return largura;
    }

    @Override
    public float getAltura() {
        return altura;
    }

    @Override
    protected Shape defineFormato() {
        EdgeShape formato = new EdgeShape();
        formato.set(0, 0, 2f, 0);
        return formato;
    }

    @Override
    protected void configuraFixture() {
        super.configuraFixture();
        defFixture.filter.categoryBits = FiltrosColisoes.TERRENO;
        defFixture.filter.maskBits = (FiltrosColisoes.PERSONAGEM_JOGAVEL | FiltrosColisoes.INIMIGO);
    }

    @Override
    public boolean contains(Vector2 point) {
        return point.x >= corpo.getPosition().x - largura / 2 &&
                point.x <= corpo.getPosition().x + largura / 2 &&
                point.y >= corpo.getPosition().y &&
                point.y <= corpo.getPosition().y + altura;
    }

    @Override
    public boolean contains(float x, float y) {
        return x >= corpo.getPosition().x - largura &&
                x <= corpo.getPosition().x + largura &&
                y >= corpo.getPosition().y &&
                y <= corpo.getPosition().y + altura;
    }

    public boolean contains(ObjetoBidimensional objeto) {
        Vector2 posEscada = corpo.getPosition();
        Vector2 posObjeto = objeto.getPosicao();
        float alturaObjeto = objeto.getAltura();

        float limiteEsquerdo = posEscada.x;
        float limiteDireito = posEscada.x + largura;

        float limiteInferior = posEscada.y - altura;
        float limiteSuperior = posEscada.y + alturaObjeto;

        // 3. Verificando se o centro do personagem (posObjeto) está dentro da área
        boolean dentroDoX = posObjeto.x >= limiteEsquerdo && posObjeto.x <= limiteDireito;
        boolean dentroDoY = posObjeto.y >= limiteInferior && posObjeto.y <= limiteSuperior;

        return dentroDoX && dentroDoY;
    }

    @Override
    public String toString() {
        return "Escada [largura=" + largura + ", altura=" + altura + ", getPosicao()=" + getPosicao() + "]";
    }

}