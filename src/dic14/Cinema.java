package dic14;

public class Cinema {
    
    private final int POSTI_PER_ZONA = 100;
    private final int POSTI_TOTALI = 300;

    // Campi incapsulati
    private int numeroSpettatori = -1; 
    private int[] biglietti = new int[0];
    private int[] zonaSinistra = new int[POSTI_PER_ZONA];
    private int[] zonaCentrale = new int[POSTI_PER_ZONA];
    private int[] zonaDestra = new int[POSTI_PER_ZONA];

    private int postiSinistra = 0;
    private int postiCentrale = 0;
    private int postiDestra = 0;

   
    public int getPostiTotali() {
        return POSTI_TOTALI;
    }

    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    
    public void setNumeroSpettatori(int numeroSpettatori) {
        if (numeroSpettatori < 0) {
            System.out.println("Valore non valido! Il numero di spettatori non puo' essere negativo.");
        } else if (numeroSpettatori > POSTI_TOTALI) {
            System.out.println("Valore non valido! La sala ha al massimo " + POSTI_TOTALI + " posti.");
        } else {
            this.numeroSpettatori = numeroSpettatori;
        }
    }

    
    public void generaBiglietti() {
        if (numeroSpettatori >= 0) {
            biglietti = new int[numeroSpettatori];
            for (int i = 0; i < numeroSpettatori; i++) {
                biglietti[i] = i + 1;
            }
        }
    }

    
    public void assegnaBiglietti() {
        for (int biglietto : biglietti) {
            switch (biglietto % 3) {
                case 1:
                    zonaCentrale[postiCentrale] = biglietto;
                    postiCentrale++;
                    break;
                case 2:
                    zonaSinistra[postiSinistra] = biglietto;
                    postiSinistra++;
                    break;
                case 0:
                    zonaDestra[postiDestra] = biglietto;
                    postiDestra++;
                    break;
            }
        }
    }

    
    public void stampaRiepilogo() {
        System.out.print("Zona sinistra:     ");
        for (int i = 0; i < postiSinistra; i++) {
            System.out.print(zonaSinistra[i] + " ");
        }
        System.out.println();

        System.out.print("Zona centrale:     ");
        for (int i = 0; i < postiCentrale; i++) {
            System.out.print(zonaCentrale[i] + " ");
        }
        System.out.println();

        System.out.print("Zona destra:       ");
        for (int i = 0; i < postiDestra; i++) {
            System.out.print(zonaDestra[i] + " ");
        }
        System.out.println();

        System.out.println("Assegnati " + postiSinistra + " posti a sinistra, "
                + postiCentrale + " posti al centro, "
                + postiDestra + " posti a destra;");
        System.out.println("totale " + numeroSpettatori + " spettatori.");
    }
}