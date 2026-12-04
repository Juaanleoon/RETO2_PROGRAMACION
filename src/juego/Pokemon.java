package juego;

import java.util.Scanner;
import static juego.constantes.*;

public class Pokemon {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int opcion;
    int numeroTipos;
    String tipo1;
    String tipo2;
    String tipo3;

    do{
      System.out.printf("1. Mostrar debilidades%n2. Mostrar todos los tipos eficaces de un ataque %n3.Mostrar" +
          "las eficacias de un tipo %n4. Mostrar toda la informacion relativa de un tipo %n5. Salir %n" +
          "Que opcion quieres hacer: ");
      opcion = sc.nextInt();

      if(opcion < 1 || opcion > 5){
        System.out.println("Opcion no valida, seleccione otra.");
      }
      mostrarTipos(tiposPokemon);
      switch (opcion){
        case 1:
          do {
            System.out.print("Quieres ver la debilidades de 1 o de 2 tipos: ");
            numeroTipos = sc.nextInt();
          }while(numeroTipos < 1 || numeroTipos > 2);
          if(numeroTipos == 1){
            System.out.print("Que tipo quieres comprobar: ");
            tipo1 = sc.next();
            mostrarDebilidades1Tipo(tipo1, tiposPokemon, efectividadesPokemon);
          }else{
            System.out.print("Primer tipo: ");
            tipo1 = sc.next();
            System.out.println("Segundo tipo: ");
            tipo2 = sc.next();
            mostrarDebilidades2tipos(tipo1, tipo2, tiposPokemon, efectividadesPokemon);
          }

          break;
        case 2:
          System.out.print("De que tipo de ataque quieres que enseñe los tipos a los que es eficaz: ");
          tipo1 = sc.next();
          mostrarTiposEficaces(tipo1, tiposPokemon, efectividadesPokemon);
          break;
        case 3:
          System.out.print("De que tipo quieres ver todos los tipos eficaces: ");
          tipo1 = sc.next();
          mostrarTodosLosTiposEficaces(tipo1, tiposPokemon, efectividadesPokemon);
          break;
        case 4:
          System.out.println("Introduce el tipo atacante:");
                    tipo1 = sc.next();

                    do {
                        System.out.println("El oponente tiene 1 o 2 tipos?");
                        numeroTipos = sc.nextInt();
                    } while (numeroTipos < 1 || numeroTipos > 2);

                    if (numeroTipos == 1) {
                        System.out.println("Introduce el tipo oponente:");
                        tipo2 = sc.next();

                        mostrarInformacionTipo(tipo1, tipo2, tiposPokemon, efectividadesPokemon);

                    } else {
                        System.out.println("Introduce el primer tipo oponente:");
                        tipo2 = sc.next();

                        System.out.println("Introduce el segundo tipo oponente:");
                        tipo3 = sc.next();

                        mostrarInformacionTipo(tipo1, tipo2, tipo3, tiposPokemon, efectividadesPokemon);
                        break;
                    }
               }
       } while (opcion != 5);
   }
  public static void mostrarTipos(String[] tiposPokemon){
    for(int inI = 0; inI < tiposPokemon.length; inI++){
      System.out.print(tiposPokemon[inI]);
    }
    System.out.println();
  }

  public static void mostrarDebilidades1Tipo(String tipo, String[] tiposPokemon, double[][] efectividadesPokemon){
    int posicion = 0;
    for(int inI = 0; inI < tiposPokemon.length; inI++){
      if(tipo.equals(tiposPokemon[inI])){
        posicion = inI;
      }
    }
    for(int inI = 0; inI < efectividadesPokemon.length; inI++){
      if(efectividadesPokemon[inI][posicion] == 2){
        System.out.println(tiposPokemon[inI]);
      }
    }
  }

  public static void mostrarDebilidades2tipos(String tipo1, String tipo2, String[] tiposPokemon,
                                              double[][] efectividadesPokemon){
    int posicion1 = 0;
    int posicion2 = 0;
    double multiplicador;
    for(int inI = 0; inI < tiposPokemon.length; inI++){
      if(tipo1.equals(tiposPokemon[inI])){
        posicion1 = inI;
      } else if (tipo2.equals(tiposPokemon[inI])) {
        posicion2 = inI;
      }
    }
    for(int inI = 0; inI < efectividadesPokemon.length; inI++){
      multiplicador = efectividadesPokemon[inI][posicion1] * efectividadesPokemon[inI][posicion2];
      if(multiplicador == 4){
        System.out.printf("%s : x4(2*2 = 4 doblemente eficaz%n", tiposPokemon[inI]);
      } else if (multiplicador == 2){
        if(efectividadesPokemon[inI][posicion1] == 2){
          System.out.printf("%s : x2(2*1 = 1, el tipo %s es neutro contra el tipo %s%n", tiposPokemon[inI],
              tiposPokemon[inI], tiposPokemon[posicion2]);
        }
      }
    }
  }

  public static void mostrarTiposEficaces(String tipo, String[] tiposPokemon,
                                          double[][] efectividadesPokemon){
    int posicion = 0;

    for(int inI = 0; inI < tiposPokemon.length; inI++){
      if(tipo.equals(tiposPokemon[inI])){
        posicion = inI;
      }
    }

    for(int inI = 0; inI < efectividadesPokemon.length; inI++){
      if(efectividadesPokemon[posicion][inI] == 2){
        System.out.println(tiposPokemon[inI]);
      }
    }
  }

  public static void mostrarTodosLosTiposEficaces(String tipo, String[] tiposPokemon,
                                                  double[][] efectividadesPokemon){
    int posicion = 0;
    double multiplicador;

    for(int inI = 0; inI < tiposPokemon.length; inI++){
      if(tipo.equals(tiposPokemon[inI])){
        posicion = inI;
      }
    }

    for(int inI = 0; inI < efectividadesPokemon[posicion].length; inI++){
      multiplicador = efectividadesPokemon[posicion][inI];
      if(multiplicador == 0){
        System.out.printf("%s :   NO AFECTA%n", tiposPokemon[inI]);
      } else if (multiplicador == 0.5){
        System.out.printf("%s :   NO MUY EFICAZ%n", tiposPokemon[inI]);
      } else if (multiplicador == 1){
        System.out.printf("%s :   NEUTRO%n", tiposPokemon[inI]);
      } else if(multiplicador == 2){
        System.out.printf("%s :   MUY EFICAZ%n", tiposPokemon[inI]);
      }
    }
  }
    public static void mostrarInformacionTipo (String tipo1, String tipo2,
                String[]tiposPokemon,double[][] efectividadesPokemon){
            int posicion1 = 0;
            int posicion2 = 0;
            double multiplicador;

            for (int inI = 0; inI < tiposPokemon.length; inI++) {
                if (tipo1 == tiposPokemon[inI]) {
                    posicion1 = inI;
                }
                if (tipo2 == tiposPokemon[inI]) {
                    posicion2 = inI;
                }
            }

            multiplicador = efectividadesPokemon[posicion1][posicion2];

            if (multiplicador == 0) {
                System.out.println("NO AFECTA");
            } else if (multiplicador < 1) {
                System.out.println("NO MUY EFICAZ");
            } else if (multiplicador == 1) {
                System.out.println("NEUTRO");
            } else {
                System.out.println("MUY EFICAZ");
            }
        }
        public static void mostrarInformacionTipo (String tipo1, String tipo2, String tipo3,
                String[]tiposPokemon,
        double[][] efectividadesPokemon){
            int posicion1 = 0;
            int posicion2 = 0;
            int posicion3 = 0;
            double multiplicador;

            for (int inI = 0; inI < tiposPokemon.length; inI++) {
                if (tipo1 == tiposPokemon[inI]) {
                    posicion1 = inI;
                }
                if (tipo2 == tiposPokemon[inI]) {
                    posicion2 = inI;
                }
                if (tipo3 == tiposPokemon[inI]) {
                    posicion3 = inI;
                }
            }

            multiplicador = efectividadesPokemon[posicion1][posicion2] *
                    efectividadesPokemon[posicion1][posicion3];

            if (multiplicador == 0) {
                System.out.println("NO AFECTA");
            } else if (multiplicador < 1) {
                System.out.println("NO MUY EFICAZ");
            } else if (multiplicador == 1) {
                System.out.println("NEUTRO");
            } else {
                System.out.println("MUY EFICAZ");
        }
    }   
}
