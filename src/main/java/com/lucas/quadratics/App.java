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

    System.out.println("Hello World!");
  }
}
