package sudoku;

public class ValidadorSudoku {

    public static boolean movimientoValido(int[][] tablero,
                                           int fila,
                                           int columna,
                                           int numero) {

        // VALIDAR FILA
        for (int i = 0; i < 9; i++) {

            if (tablero[fila][i] == numero) {

                return false;

            }
        }

        // VALIDAR COLUMNA
        for (int i = 0; i < 9; i++) {

            if (tablero[i][columna] == numero) {

                return false;

            }
        }

        // VALIDAR SUBCUADRICULA
        int inicioFila = fila - fila % 3;
        int inicioColumna = columna - columna % 3;

        for (int i = inicioFila; i < inicioFila + 3; i++) {

            for (int j = inicioColumna; j < inicioColumna + 3; j++) {

                if (tablero[i][j] == numero) {

                    return false;

                }
            }
        }

        return true;
    }

    public static boolean tableroCompleto(int[][] tablero) {

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                if (tablero[i][j] == 0) {

                    return false;

                }
            }
        }

        return true;
    }
}