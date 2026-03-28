package aula06;

public interface Controlador {
    public abstract void ligar();
    public abstract void desligar();
    void abrirMenu();
    void fecharMenu();
    void maisVolume();
    void menosVolume();
    void ligarMudo();
    void desligarMudo();
    void play();
    void pause();
}
