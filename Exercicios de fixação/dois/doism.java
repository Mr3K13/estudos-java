package dois;

import java.util.Scanner;

public class doism {

  public static void main(String[] args) throws InterruptedException {
    Dois x = new Dois(1000);
    try (Scanner sc = new Scanner(System.in)) {
      while (true) {
        System.out.println("1 - Sacar  2 - Depositar  3 - Extrato  0 - Sair");
        if (!sc.hasNextLine()) return;
        String resposta = sc.nextLine().trim();
        if (resposta.equals("0")) return;
        if (resposta.equals("3")) {
          System.out.println(x.conta());
        } else if (resposta.equals("1") || resposta.equals("2")) {
          System.out.print("Valor: ");
          if (!sc.hasNextLine()) return;
          try {
            double valor = Double.parseDouble(sc.nextLine().replace(',', '.'));
            if (resposta.equals("1")) {
              x.saque(valor);
              System.out.println("Taxa: R$" + x.valorTaxa(valor));
            } else {
              x.deposito(valor);
            }
          } catch (IllegalArgumentException erro) {
            System.out.println("Valor inválido ou saldo insuficiente.");
          }
        } else {
          System.out.println("Opção inválida.");
        }
      }
    }
  }
}
