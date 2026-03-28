package ultraemojicombat;

public class UltraEmojiCombat {
    public static void main(String[] args) {
        Lutador[] l = new Lutador[6];
        l[0] = new Lutador("Pretty boy", "França", 31, 175, 68.9, 11, 2, 1);
        l[1] = new Lutador("Putscript", "Brasil", 29, 168, 57.8, 14, 2, 3);

        Luta UEC01 = new Luta();
        UEC01.marcarLuta(l[0], l[0]);
        UEC01.lutar();
        UEC01.lutar();
    }
}
