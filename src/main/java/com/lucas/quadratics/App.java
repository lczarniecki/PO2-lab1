package com.lucas.quadratics;

/** Hello world! */
public class App {
  public static void main(String[] args) {
    if (args.length != 3) {
      System.err.println("Invalid number of arguments");
      System.exit(1);
    }

    Double coeficiants[] = new Double[3];
    try {
      for (int i = 0; i < 3; i++) coeficiants[i] = Double.parseDouble(args[i]);
    } catch (Exception a) {
      System.err.println(
          "Podane argumenty nie są typu zmiennoprzecinkowego - nie mozna znalexc rozwiazania!");
    }
    Double delta = coeficiants[1] * coeficiants[1] - 4 * coeficiants[0] * coeficiants[2];
    final Double epsilon = 1e-9;

    if (delta < -epsilon) {
      System.out.println("To rownanie nie ma rozwiazan!");
    } else if (delta <= epsilon) {
      System.out.println(
          "To rownanie ma jedno rozwiązenie podwójne: x = "
              + (-coeficiants[1] / (2 * coeficiants[0])));
    } else {
      System.out.println(
          "To rownanie ma dwa rozwiązania: x = "
              + ((-coeficiants[1] - Math.sqrt(delta)) / (2 * coeficiants[0]))
              + " oraz x = "
              + ((-coeficiants[1] + Math.sqrt(delta)) / (2 * coeficiants[0])));
    }
    System.exit(0);
  }
}
