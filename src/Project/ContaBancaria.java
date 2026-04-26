package Project;

public class ContaBancaria {

    private String nome;
    private int numeroConta;
    private double saldo;

    public ContaBancaria() {    
    }

    public ContaBancaria(String nome,int numeroConta) {
        this.nome = nome;
        this.numeroConta = numeroConta;
    }

    public ContaBancaria(String nome, int numeroConta, double depositoInicial) {
        this.nome = nome;
        this.numeroConta = numeroConta;
        depositar(depositoInicial);
    }

    public double depositar(double valor){
        this.saldo += valor;
        return saldo;
    }

    public double sacar(double valor){
        this.saldo -= valor + 5;
        return saldo;
    }

    public String alterarNome(String nome){
        this.nome = nome;
        return nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String toString(){
        return "Titular: " + nome + " | Numero da conta: " + numeroConta + " | Saldo: R$ " + saldo;
    }

}
