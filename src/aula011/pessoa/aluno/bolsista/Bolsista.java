package aula011.pessoa.aluno.bolsista;

import aula011.pessoa.aluno.Aluno;

public class Bolsista extends Aluno{
    private float bolsa;
    
    public void renovarBolsa(){
        System.out.println("Renovando bolsa de "+this.nome+".");
    }
    
    @Override
    public void pagarMensalidade() {
        System.out.println(this.nome+" é bolsista! Pagamento Facilitado.");
    }

    public float getBolsa() {
        return bolsa;
    }

    public void setBolsa(float bolsa) {
        this.bolsa = bolsa;
    }
}
