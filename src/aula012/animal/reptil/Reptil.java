package aula012.animal.reptil;

import aula012.animal.Animal;

public class Reptil extends Animal{
    private String corEscama;

    @Override
    public void alimentar() {
        System.out.println("Comendo vegetais");
    }

    @Override
    public void emitirSom() {
        System.out.println("som de Reptil");
    }

    @Override
    public void locomover() {
        System.out.println("Rastejando");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }


}
