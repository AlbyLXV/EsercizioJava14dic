package dic14;

import java.util.ArrayList;

public class Cinema {
    
    private final int POSTI_TOTALI = 300;

    
    private int numeroSpettatori = -1; 
    private ArrayList<Integer> biglietti = new ArrayList<Integer>();
    private ArrayList<Integer> zonaSinistra = new ArrayList<Integer>();
    private ArrayList<Integer> zonaCentrale = new ArrayList<Integer>();
    private ArrayList<Integer> zonaDestra = new ArrayList<Integer>();

    
    public int getPostiTotali() {
        return POSTI_TOTALI;
    }

    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    public ArrayList<Integer> getBiglietti() {
        return biglietti;
    }

    public ArrayList<Integer> getZonaSinistra() {
        return zonaSinistra;
    }

    public ArrayList<Integer> getZonaCentrale() {
        return zonaCentrale;
    }

    public ArrayList<Integer> getZonaDestra() {
        return zonaDestra;
    }

    
    public void setNumeroSpettatori(int numeroSpettatori) {
        if (numeroSpettatori < 0) {
            System.out.println("Valore non valido! Il numero di spettatori non puo' essere negativo.");
        } else if (numeroSpettatori > getPostiTotali()) {
            int spettatoriFuori = numeroSpettatori - getPostiTotali();
            System.out.println("Sala al completo! Assegnati tutti i " + getPostiTotali()
                    + " posti disponibili; spettatori rimasti fuori: " + spettatoriFuori + ".");
            this.numeroSpettatori = getPostiTotali();
        } else {
            this.numeroSpettatori = numeroSpettatori;
        }
    }

    
    public void generaBiglietti() {
        for (int i = 1; i <= getNumeroSpettatori(); i++) {
            getBiglietti().add(i);
        }
    }

    
    public void assegnaBiglietti() {
        for (int biglietto : getBiglietti()) {
            switch (biglietto % 3) {
                case 1:
                    getZonaCentrale().add(biglietto);
                    break;
                case 2:
                    getZonaSinistra().add(biglietto);
                    break;
                case 0:
                    getZonaDestra().add(biglietto);
                    break;
            }
        }
    }

    
    private void stampaZona(String etichetta, ArrayList<Integer> zona) {
        System.out.print(etichetta);
        for (int biglietto : zona) {
            System.out.print(biglietto + " ");
        }
        System.out.println();
    }

    
    public void stampaRiepilogo() {
        stampaZona("Zona sinistra:     ", getZonaSinistra());
        stampaZona("Zona centrale:     ", getZonaCentrale());
        stampaZona("Zona destra:       ", getZonaDestra());

        System.out.println("Assegnati " + getZonaSinistra().size() + " posti a sinistra, "
                + getZonaCentrale().size() + " posti al centro, "
                + getZonaDestra().size() + " posti a destra;");
        System.out.println("totale " + getNumeroSpettatori() + " spettatori.");
    }
}