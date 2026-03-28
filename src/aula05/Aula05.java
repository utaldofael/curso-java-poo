package aula05;

public class Aula05 {
    public static void main(String[] args) {
        ContaBanco c1 = new ContaBanco();
        c1.abrirConta("CC");
        c1.depositar(100);
        c1.sacar(1000);
        c1.sacar(1000);
        c1.pagarMensal();

        ContaBanco c2 = new ContaBanco();
        c2.abrirConta("CP");
        c2.depositar(100);
        c2.sacar(1000);
        c2.sacar(1000);
        c2.pagarMensal();
    }
}
