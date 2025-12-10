
public class HundirLaFlota {

    private Tablero tablero;

    public static void main(String[] args) {
        HundirLaFlota juego = new HundirLaFlota();
        juego.iniciar();
    }

    public void iniciar() {
        tablero = new Tablero(10);

        modoFacil();

        tablero.mostrar();
    }

    public void modoFacil() {
        colocarTodosLosBarcos('L', 5, 'B', 3, 'A', 1, 'P', 1);
    }

    public void colocarTodosLosBarcos(char lancha, int nLanchas,
                                      char buque, int nBuques,
                                      char acorazado, int nAcorazados,
                                      char portaavion, int nPortaaviones) {

        addShip(lancha, nLanchas, 1, false);
        addShip(buque, nBuques, 3, false);
        addShip(acorazado, nAcorazados, 4, false);
        addShip(portaavion, nPortaaviones, 5, true);
    }

    public void addShip(char tipo, int numero, int tamaño, boolean vertical) {
        for (int i = 0; i < numero; i++) {
            tablero.colocarBarco(tamaño, tipo, vertical);
        }
    }
}
