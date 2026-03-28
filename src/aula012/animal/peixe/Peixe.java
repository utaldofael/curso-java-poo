package aula012.animal.peixe;

import aula012.animal.Animal;

public class Peixe extends Animal{
    private String corEscama;

    @Override
    public void alimentar() {
        System.out.println("Comendo substâncias");
    }

    @Override
    public void emitirSom() {
        System.out.println("Peixe não faz som.");
    }

    @Override
    public void locomover() {
        System.out.println("Nadando");
    }

    public void soltarBolha(){
        System.out.println("Soltou uma bolha.");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }

}
