import java.util.Scanner;

public class kaprekar {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int iNumero;

    

  }

  public static boolean comprobarNumero(String numero){
   boolean esKaprekar = false;
    String mitad1 = "";
    String mitad2 = "";
    if(numero != 0) {
      int iNumeroCuadrado = numero * numero;
      String sNumero = String.valueOf(iNumeroCuadrado);
      for (int inI = 0; inI < (sNumero.length()) / 2; inI++) {
        mitad1 += sNumero.charAt(inI);
      }
      for (int inI = (sNumero.length()) / 2; inI < sNumero.length(); inI++) {
        mitad2 += sNumero.charAt(inI);
      }
      int suma = Integer.valueOf(mitad1) + Integer.valueOf(mitad2);

      if (suma == numero) {
        esKaprekar = true;
      }
    }

    return esKaprekar;
  }
}
