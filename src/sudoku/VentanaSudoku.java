package sudoku;

 import java.awt.GridLayout;
 import javax.swing.JFrame;
 import javax.swing.JOptionPane;
 import javax.swing.JPanel;
 import javax.swing.JTextField;

public class VentanaSudoku extends JFrame {

    private JTextField[][] celdas;
    private Sudoku sudoku;

    public VentanaSudoku() {

        sudoku = new Sudoku();

        setTitle("Sudoku DAM");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 9));

        celdas = new JTextField[9][9];

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                JTextField campo = new JTextField();

                celdas[i][j] = campo;

                panel.add(campo);

            }
        }

        add(panel);

        generarJuego();
    }

    private void generarJuego() {

        String[] opciones = {
                "FACIL",
                "MEDIO",
                "DIFICIL"
        };

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Selecciona la dificultad",
                "Dificultad Sudoku",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        Dificultad dificultad;

        if (seleccion == null) {

            dificultad = Dificultad.FACIL;

        } else {

            dificultad = Dificultad.valueOf(seleccion);

        }

        GeneradorSudoku generador =
                new GeneradorSudoku();

        generador.generar(
                sudoku.getTablero(),
                dificultad
        );

        actualizarVista();
    }
    private void actualizarVista() {

        int[][] tablero = sudoku.getTablero();

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                if (tablero[i][j] != 0) {

                    celdas[i][j].setText(
                            String.valueOf(tablero[i][j])
                    );

                }
            }
        }
    }

    private void comprobarVictoria() {

        if (ValidadorSudoku.tableroCompleto(
                sudoku.getTablero())) {

            JOptionPane.showMessageDialog(
                    this,
                    "¡Has completado el Sudoku!"
            );
        }
    }
}