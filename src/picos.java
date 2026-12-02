import java.util.Random;
import java.util.Scanner;

public class picos {
  public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    Random rand = new Random();
    int iPosX;
    int iPosY;

    int [][] matriz = crearMatriz(sc, rand);

    for(int inI = 0; inI < matriz.length; inI++){
      for(int iJ = 0; iJ < matriz[inI].length; iJ++){
        System.out.print(matriz[inI][iJ]);
      }
      System.out.println();
    }
    /*te lo dejo asi, esto es solo para ver que la matriz se crea bien*/

    do{
      System.out.print("Introduce la posicion X que quieras comprobar: ");
      iPosX = sc.nextInt();
      System.out.print("Introduce la posicion Y que quieras comprobar: ");
      iPosY = sc.nextInt();
    }while((iPosX < 0) || (iPosY < 0) || (iPosX > matriz.length) || (iPosY > matriz.length));

    comprobarPosicion(matriz, iPosX, iPosY);
  }

  public static int[][] crearMatriz(Scanner sc, Random rand){
    int iN;
    do {
      System.out.print("Introduce el tamaño que quieres que tenga la matriz: ");
      iN = sc.nextInt();
    }while(iN <= 0);

    int[][] matriz = new int[iN][iN];

    for(int inI = 0; inI < matriz.length; inI++){
      for(int iJ = 0; iJ < matriz[inI].length; iJ++){
        matriz[inI][iJ] = rand.nextInt(10);
      }
    }
    return  matriz;
  }

  public static void comprobarPosicion( int [][] matriz, int iX, int iY){
    if(comprobarPico(matriz, iX, iY)){
      System.out.println("El punto elegido es un pico");
    } else if (comprobarValle(matriz,iX,iY)){
      System.out.println("El punto elegido esta en un valle");
    } else if(comprobarMeseta(matriz, iX, iY)){
      System.out.println("El punto elegido es meseta");
    }
  }

  public static boolean comprobarPico(int [][] matriz, int iX, int iY){
    //Lo hace bien pero falla si es te da la posicion en algun borde de la matriz
    boolean esPico = true;
    for(int inI = (iY - 1); inI <  (iY + 1);inI++){
      for(int iJ = (iX - 1); iJ < (iX + 1);iJ++) {
        if (inI >= 0 && inI < matriz.length && iJ >= 0 && iJ < matriz.length) {
            if (matriz[inI][iJ] > matriz[iY][iX]) {
              esPico = false;
            }
        }
      }
    }
    return esPico;
  }

  public static boolean comprobarValle(int [][] matriz, int iX, int iY){
    //Lo hace bien pero falla si es te da la posicion en algun borde de la matriz
    boolean esValle = true;
    for(int inI = (iY - 1); inI <  (iY + 1);inI++){
      for(int iJ = (iX - 1); iJ < (iX + 1);iJ++){
        if(inI >= 0 && inI < matriz.length && iJ>=0 && iJ < matriz.length) {
            if (matriz[inI][iJ] < matriz[iY][iX]) {
              esValle = false;
            }
        }
      }
    }
    return esValle;
  }

  public static boolean comprobarMeseta(int [][] matriz, int iX, int iY){
    //Lo hace bien pero falla si es te da la posicion en algun borde de la matriz
    boolean esMeseta = false;
    int iContador = 0;
    int iContadorIguales = 0;
    double dSumaAdyacentes = 0;

    for(int inI = (iY - 1); inI <  (iY + 1);inI++){
      for(int iJ = (iX - 1); iJ < (iX + 1);iJ++){
        iContador++;
        dSumaAdyacentes += matriz[inI][iJ];
        if((inI != iY) && (iJ != iX))
            if(matriz[inI][iJ] == matriz[iX][iY]){
              iContadorIguales++;
            }
      }
    }
    double media = dSumaAdyacentes / iContador;
    if((iContadorIguales >= 3) || (dSumaAdyacentes == matriz[iY][iX])){
      esMeseta = true;
    }
    return esMeseta;
  }
}
