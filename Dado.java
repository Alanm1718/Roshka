import java.util.Arrays;

public class Dado {

    int numerFace;
    int tiradas[];

    // Constructor
    public Dado(int numerFace, int numeroDados) {
        this.numerFace = numerFace;
        tiradas = new int[numeroDados];
    }
    public void tirarDados() {
        for (int i = 0; i < tiradas.length; i++) {
            tiradas[i] = (int) (Math.random() * numerFace + 1);
        }

        System.out.println("Dados lanzados: " + Arrays.toString(tiradas));

        verificarJugada();
    }

    private void verificarJugada() {
        int[] conteo = new int[numerFace + 1];

        for (int dado : tiradas) {
            conteo[dado]++;
        }

        Arrays.sort(tiradas);

        boolean generala = false;
        boolean poker = false;
        boolean full = false;
        boolean escalera = false;

        boolean hay3 = false, hay2 = false;


        for (int c : conteo) {
            if (c == 5) generala = true;
            if (c == 4) poker = true;
            if (c == 3) hay3 = true;
            if (c == 2) hay2 = true;
        }

        if (hay3 && hay2) full = true;


        if (Arrays.equals(tiradas, new int[]{1, 2, 3, 4, 5}) ||
                Arrays.equals(tiradas, new int[]{2, 3, 4, 5, 6}) ||
                Arrays.equals(tiradas, new int[]{3, 4, 5, 6, 1})) {
            escalera = true;
        }


        if (generala) System.out.println(" GENERALA");
        else if (poker) System.out.println(" POKER");
        else if (full) System.out.println("FULL");
        else if (escalera) System.out.println("ESCALERA");
        else System.out.println(" NADA");
    }
}
