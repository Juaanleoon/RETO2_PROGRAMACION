import java.util.Scanner;

public class kaprekar {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String sNumero;
    boolean bEsKaprekar;

    do{
      System.out.print("Introduce el numero que quieras a comprobar entre 1 y 65536, para terminar " +
          "introduce 0: ");
      sNumero = sc.next();
    }while(sNumero != "0");

  }

  public static boolean comprobarNumero(String numero){
    boolean esKaprekar = false;




    return esKaprekar;
  }
}
