import java.util.Random;

public class Tablero {
    //Guarda el tablero
    private char[][] tablero;

    // Le da tamaño al tablero e inicializa
    public Tablero(int tamaño){
        tablero = new char[tamaño][tamaño];
        inicializar();
    }
    // Inicializa el tablero 
    private void inicializar(){
        for(int i = 0; i < tablero.length ; i++){
            for(int j = 0; j < tablero.length ; j++){
                tablero[i][j] = '-';
            }
        }
    }

    // Muestra el tablero
  public void mostrar(){
    System.out.print("  "); 
    for(int j = 0; j < tablero.length; j++) System.out.print(j + " ");
    System.out.println();

    for(int i = 0; i < tablero.length ; i++){
        System.out.print((char)('A'+i) + " "); 
        for(int j = 0; j < tablero.length ; j++){
            System.out.print(tablero[i][j] + " ");
        }
        System.out.println();
    }
}

    public char[][] getTablero(){
        return tablero;
    }

    //Metodo para colocar barcos en tablero
    public void colocarBarco(int tamaño, char tipo, boolean vertical){
           Random random = new Random();
    boolean colocado = false;
    while(!colocado){
        int fila = vertical? random.nextInt(tablero.length - tamaño +1):random.nextInt(tablero.length);
        int col = vertical?random.nextInt(tablero[0].length):random.nextInt(tablero[0].length- tamaño +1);
        if(sePuedeColocar(fila, col, tamaño, vertical)){
            for(int i = 0; i < tamaño; i++){
                if(vertical){
                    tablero[fila+i][col] = tipo;
                }else{
                    tablero[fila][col+i] = tipo;
                }
            }
            colocado=true;
        }
        
    }
    }
    //Método para comprobar colisiones
    private boolean sePuedeColocar(int fila, int col, int tamaño, boolean vertical){
        // Comprobar si cabe
        if(vertical){
            if(fila + tamaño > tablero.length) return false;
        }else {
            if(col + tamaño > tablero[0].length) return false;
        }

        //Comprobar que no se solapa
        for(int i = 0; i < tamaño; i++){
            if(vertical){
                if(tablero[fila+i][col] != '-')return false;
            }else {
                if(tablero[fila][col+i] != '-')return false;
            }
        }

        return true;
    }
}
