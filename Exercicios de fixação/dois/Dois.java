package dois;

public class Dois {
  double total;

  public Dois(double totalInicial) {
    this.total = totalInicial;
  }

  public void saque(double saque) {
    double taxa = valorTaxa(saque);
    if (!Double.isFinite(saque) || saque <= 0 || saque + taxa > total) throw new IllegalArgumentException();
    this.total -= (saque + taxa);
  }

  public void deposito(double valor) {
    if (valor <= 0 || !Double.isFinite(total + valor)) throw new IllegalArgumentException();
    this.total += valor;
  }

  public String conta() {
    return ("\nO seu saldo total é de: " + this.total + "\n");
  }

  public double valorTaxa(double valor) {
    return (valor * 0.05);
  }
}
