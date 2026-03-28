package aula012.animal.mamifero.canguru;

import aula012.animal.mamifero.Mamifero;

public class Canguru extends Mamifero {
    public void usarBolsa(){
        System.out.println("Usando bolsa");
    }

    @Override
    public void locomover() {
        System.out.println("Saltando.");
    }
}
