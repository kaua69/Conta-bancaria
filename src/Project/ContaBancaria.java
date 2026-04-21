package Project;

public class ContaBancaria {

    public String titular;
    public int numeroConta;
    public double saldo;

    public String exibirSaldo(){
        return "Titular: " + titular + " | Saldo: R$ " + saldo;
    }

    public double depositar(double valor){
        this.saldo += valor;
        return saldo;
    }

    public double sacar(double valor){
        this.saldo -= valor;
        return saldo;
    }

}
