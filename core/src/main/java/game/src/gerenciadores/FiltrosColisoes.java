package game.src.gerenciadores;

public class FiltrosColisoes {
    public static final short PERSONAGEM_JOGAVEL = 1; // 0000000000000001
    public static final short INIMIGO = 2; // 0000000000000010
    public static final short TERRENO = 4; // 0000000000000100
    public static final short ESCADA = 8; // 0000000000001000
    public static final short ESCUDO = 16; // 0000000000010000
    public static final short INVENCIVEL = 32; // 0000000000100000
    public static final short ITEM_COLETAVEL = 64; // 0000000001000000
    public static final short ATAQUE = 128; // 0000000010000000
    public static final short SENSOR = 256; // 0000000100000000
}
