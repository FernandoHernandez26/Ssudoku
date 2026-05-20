package sudoku;

import java.util.Random;

public class GeneradorSudoku {

    private Random random = new Random();

    public void generar(int[][] tablero,
            Dificultad dificultad) {

int pistas = 0;

switch (dificultad) {

case FACIL:
   pistas = 45;
   break;

case MEDIO:
   pistas = 30;
   break;

case DIFICIL:
   pistas = 18;
   break;
}

for (int i = 0; i < pistas; i++) {

int fila = random.nextInt(9);
int columna = random.nextInt(9);
int numero = random.nextInt(9) + 1;

tablero[fila][columna] = numero;

  }
 }
}