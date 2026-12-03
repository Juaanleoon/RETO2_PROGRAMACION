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

    do{
      System.out.printf("1. Mostrar debilidades%n2. Mostrar todos los tipos eficaces de un ataque %n3.Mostrar" +
          "las eficacias de un tipo %n4. Mostrar toda la informacion relativa de un tipo %n5. Salir %n" +
          "Que opcion quieres hacer: ");
      opcion = sc.nextInt();

      if(opcion < 1 || opcion > 5){
        System.out.println("Opcion no valida, seleccione otra.");
      }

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
          break;
        case 3:
          break;
        case 4:
          break;
      }

    }while(opcion != 5);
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
}
