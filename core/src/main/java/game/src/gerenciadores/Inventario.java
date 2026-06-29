package game.src.gerenciadores;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.Texture;

import game.src.componentes.objetos.interativos.ItemColetavel;

public class Inventario {

    public static final int LINHAS = 2;
    public static final int COLUNAS = 2;

    private ItemColetavel[][] slots = new ItemColetavel[LINHAS][COLUNAS];

    public boolean adicionar(ItemColetavel item) {
        for (int l = 0; l < LINHAS; l++) {
            for (int c = 0; c < COLUNAS; c++) {
                if (slots[l][c] == null) {
                    slots[l][c] = item;
                    return true;
                }
            }
        }
        return false;
    }

    public ItemColetavel usar() {
        for (int l = 0; l < LINHAS; l++) {
            for (int c = 0; c < COLUNAS; c++) {
                if (slots[l][c] != null) {
                    ItemColetavel item = slots[l][c];
                    slots[l][c] = null;
                    return item;
                }
            }
        }
        return null;
    }

    public ArrayList<Texture> getTextures() {
        ArrayList<Texture> texturas = new ArrayList<>();

        for (int l = 0; l < LINHAS; l++) {
            for (int c = 0; c < COLUNAS; c++) {
                if (slots[l][c] != null) {
                    texturas.add(slots[l][c].getTexture());
                }
            }
        }
        return texturas;
    }
}