package sudoku;

public class Sudoku {

    private int[][] tablero;

    public Sudoku() {

        tablero = new int[9][9];

    }

    public int[][] getTablero() {

        return tablero;

    }

    public void setNumero(int fila, int columna, int numero) {

        tablero[fila][columna] = numero;

    }

    public int getNumero(int fila, int columna) {

        return tablero[fila][columna];

    }
}