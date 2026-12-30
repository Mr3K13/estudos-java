package um;

import java.util.Scanner;

public class umm {
  public static void main(String[] args) {
    um x = new um();
    Scanner sc = new Scanner(System.in);
    System.out.print("Qual o primeiro valor do cateto? ");
    x.a = (sc.nextInt());

    System.out.print("Qual o segundo valor do cateto? ");

    x.b = (sc.nextInt());
    x.Hypotenusa();

    sc.close();
  }
}