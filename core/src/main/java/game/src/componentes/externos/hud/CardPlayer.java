package game.src.componentes.externos.hud;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Stack;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import game.src.gerenciadores.GerenciadorDeAssets;

public class CardPlayer extends Table {
    private int vidasQuantidade;
    private Table vidas;
    private Table itens;
    private Image fundo;
    private TextureRegion regiaoPersonagem;
    private Image personagem;
    private String nome;
    private Texture spritesheet;
    private int tipoFundo;

    public CardPlayer(int vidasQuantidade, int tipo, String nome) {
        spritesheet = GerenciadorDeAssets.getInstancia().getTexture("HUD");
        this.vidasQuantidade = vidasQuantidade;
        this.vidas = new Table();
        this.tipoFundo = tipo;
        this.itens = new Table();

        if (tipoFundo == 0) {
            TextureRegion regiaoFundo = new TextureRegion(spritesheet, 10, 190, 78, 40);
            this.fundo = new Image(regiaoFundo);
        } else {
            TextureRegion regiaoFundo = new TextureRegion(spritesheet, 112, 190, 68, 40);
            this.fundo = new Image(regiaoFundo);
        }

        switch (nome) {
            case "Erik":
                this.regiaoPersonagem = new TextureRegion(spritesheet, 8, 56, 32, 23);
                this.nome = "Erik";
                break;
            case "Baleog":
                this.regiaoPersonagem = new TextureRegion(spritesheet, 56, 56, 32, 23);
                this.nome = "Baleog";
                break;
            case "Olaf":
                this.regiaoPersonagem = new TextureRegion(spritesheet, 104, 56, 32, 23);
                this.nome = "Olaf";
                break;
            default:
                this.regiaoPersonagem = new TextureRegion(spritesheet, 176, 56, 32, 23);
                ;
                this.nome = "";
                break;
        }
        this.personagem = new Image(regiaoPersonagem);
        configurar();
    }

    public void atualizarPersonagem() {
        switch (this.nome) {
            case "Erik":
                this.regiaoPersonagem.setRegion(8, 120, 32, 23);
                break;
            case "Baleog":
                this.regiaoPersonagem.setRegion(56, 120, 32, 23);
                break;
            case "Olaf":
                this.regiaoPersonagem.setRegion(104, 120, 32, 23);
                break;
            default:
                this.regiaoPersonagem.setRegion(176, 120, 32, 23);
                break;
        }
    }

    public void configurar() {
        Stack stackPreenchimento = new Stack();
        stackPreenchimento.add(fundo);

        Table conteudoInterno = new Table();
        conteudoInterno.left().top();

        if (tipoFundo == 0) {
            conteudoInterno.padLeft(33).padTop(12);
        } else {
            conteudoInterno.padLeft(25).padTop(12);
        }

        Table ladoEsquerdo = new Table();
        ladoEsquerdo.left().top();

        if (tipoFundo == 0) {
            ladoEsquerdo.add(personagem).size(76, 60).left();
        } else {
            ladoEsquerdo.add(personagem).size(85, 60).left();
        }

        ladoEsquerdo.row();
        ladoEsquerdo.add(vidas).left().padTop(5).padLeft(2);

        Table ladoDireito = new Table();
        ladoDireito.left().top();
        ladoDireito.add(itens).top().left().padTop(5).padLeft(2);

        conteudoInterno.add(ladoEsquerdo).top().left().padRight(1);
        conteudoInterno.add(ladoDireito).top().left();

        stackPreenchimento.add(conteudoInterno);
        this.add(stackPreenchimento).size(192, 96);

        atualizarVidas(vidasQuantidade);
    }

    public void atualizarVidas(int novasVidas) {
        this.vidasQuantidade = novasVidas;
        vidas.clearChildren();
        TextureRegion regiaoVida = new TextureRegion(spritesheet, 256, 209, 7, 7);

        for (int i = 0; i < vidasQuantidade; i++) {
            Image vidaImg = new Image(regiaoVida);
            vidas.add(vidaImg).size(12, 12).padRight(2);
        }
        if (vidasQuantidade == 0) {
            atualizarPersonagem();
        }
        this.invalidateHierarchy();
    }

    public void atualizarItens(ArrayList<Texture> texturas) {
        itens.clearChildren();
        for (int i = 0; i < texturas.size(); i++) {
            if(texturas.get(i)!=null) {
                Image img = new Image(texturas.get(i));
                if (i == 2) {
                    itens.row();
                }
                itens.add(img).size(40, 40).padRight(1);
            }
        }
        this.invalidateHierarchy();
    }
}