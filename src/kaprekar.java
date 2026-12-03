import java.util.Scanner;

public class kaprekar {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int iNumero;

    do {
            do {
                System.out.println("Introduce el numero que quieras comprobar entre 1 y 65536, para terminar introduce 0: ");
                iNumero = sc.nextInt();
            } while (iNumero < 0 || iNumero > 65536);

            if (iNumero != 0) {
                if (comprobarNumero(iNumero)) {
                    System.out.println("El numero es Kaprekar");
                } else {
                    System.out.println("El numero no es Kaprekar");
                }
            }
        } while (iNumero != 0);
    }

  public static boolean comprobarNumero(int numero){
   boolean esKaprekar = false;
    String mitad1 = "0";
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
