package aula05;

public class ContaBanco {
    public int numConta;
    protected String tipo; //CC = conta corrente, CP = Conta poupança
    private String dono;
    private double saldo;
    private boolean status;

    public ContaBanco() {
        System.out.println("--------BANCO--------");
        this.setStatus(false);
        this.setSaldo(0);
    }

    public void abrirConta(String tipo) {
        if (!this.isStatus()) {
            this.setStatus(true);
            this.setTipo(tipo);
            if (this.getTipo() == "CC") {
                this.setSaldo(50);
                System.out.println("Você criou uma Conta Corrente!");
            } else if (this.getTipo() == "CP") {
                this.setSaldo(150);
                System.out.println("Você criou uma Conta Popança!");
            } else {
                System.out.println("Esse tipo de conta não existe.\nTipos: \nCC (Conta Corrente)\nCP (Conta Poupança)");
            }
        } else {
            System.out.println("Você já tem uma conta em nosso banco!");
        }
    }

    public void fecharConta() {
        if (this.isStatus()) {
            if (this.getSaldo() == 0) {
                this.setStatus(false);
                System.out.println("Sua conta foi fechada com sucesso.");
            } else {
                System.out.println("Sua conta ainda possui saldo ativo ou possui saldo negativo. Não é possivel encerra-lá.");
            }
        } else {
            System.out.println("Você não tem uma conta para fechar!");
        }
    }

    public void depositar(double valor) {
        if (this.isStatus()) {
            this.setSaldo(this.getSaldo() + valor);
            System.out.println("Você efetuou um deposito de R$"+valor+" na sua conta.");
        } else {
            System.out.println("Você não possui uma conta!");
        }
    }

    public void sacar(double valor) {
        if (this.isStatus()) {
            if (this.getSaldo() > 0) {
                if (valor <= 1000) {
                    this.setSaldo(this.getSaldo() - valor);
                    System.out.println("Você efetuou um saque de R$"+valor+" na sua conta.");
                } else {
                    System.out.println("Você não pode sacar mais de R$1000 de vez.");
                }
            } else {
                System.out.println("Seu saldo está negativo. Não é possivel sacar.");
            }
        } else {
            System.out.println("Você não possui uma conta!");
        }
    }

    public void pagarMensal() {
        if (this.isStatus()) {
            if (this.getTipo() == "CC") {
                this.setSaldo(this.getSaldo() - 12);
                System.out.println("Foi cobrado a mensalidade de R$12.00 da sua conta.");
            }
            if (this.getTipo() == "CP") {
                this.setSaldo(this.getSaldo() - 20);
                System.out.println("Foi cobrado a mensalidade de R$20.00 da sua conta.");
            }
        } else {
            System.out.println("Você não possui uma conta!");
        }
    }

    //--------------GETTERS AND SETTERS------------------

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
