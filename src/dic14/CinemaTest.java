package dic14;

import java.util.Scanner;

public class CinemaTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Cinema mioCinema = new Cinema();

        
        do {
            System.out.print("Inserisci il numero totale di spettatori (0 - "
                    + mioCinema.getPostiTotali() + "): ");
            int spettatori = input.nextInt();
            mioCinema.setNumeroSpettatori(spettatori);
        } while (mioCinema.getNumeroSpettatori() == -1);

        mioCinema.generaBiglietti();
        mioCinema.assegnaBiglietti();
        System.out.println();
        mioCinema.stampaRiepilogo();
        
        
        input.close();
		System.exit(0);
    }
}