package game.src.componentes.hud;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Stack;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import game.src.gerenciadores.GerenciadorDeAssets;
import com.badlogic.gdx.graphics.Texture;
import game.src.gerenciadores.Inventario;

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

        if(tipoFundo==0) {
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
                this.regiaoPersonagem = new TextureRegion(spritesheet, 176, 56, 32, 23);;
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
    //this.itens = new Table();
    Stack stackPreenchimento = new Stack();
    stackPreenchimento.add(fundo);

    Table conteudoInterno = new Table();
    conteudoInterno.left().top().padLeft(35).padTop(15);
    if(tipoFundo==0) {
        conteudoInterno.left().top().padLeft(35).padTop(15);
        conteudoInterno.add(personagem).size(76, 60).padBottom(2); 
    } else {
        conteudoInterno.left().top().padLeft(25).padTop(15);
        conteudoInterno.add(personagem).size(85, 60).padBottom(2); 
    }
    conteudoInterno.row(); 
    conteudoInterno.add(vidas).left().padTop(2);
    //conteudoInterno.row();
    //conteudoInterno.add(itens).left().padTop(2);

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
        if(vidasQuantidade == 0) {
            atualizarPersonagem();
        }
        this.invalidateHierarchy();
    }

    public void atualizarItens(int quantidade) {
    itens.clearChildren();
    Texture texFruta = GerenciadorDeAssets.getInstancia().getTexture("fruta");
    for (int i = 0; i < quantidade; i++) {
        Image imgFruta = new Image(texFruta);
        itens.add(imgFruta).size(12, 12).padRight(2);
    }
    this.invalidateHierarchy();
}
}