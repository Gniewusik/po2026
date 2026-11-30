package symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyPrzebieg;
    private int iloscBiegow = 5;
    private int aktualnePrzelozenie = 1;
    private Sprzeglo sprzeglo = new Sprzeglo();

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public void zwiekszBieg() {
        if (!sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie mozna zmienic biegu bez sprzegla!");
        }
        if (aktualnePrzelozenie == -1) aktualnePrzelozenie = 1;
        else if (aktualnePrzelozenie < iloscBiegow) aktualnePrzelozenie++;
    }

    public void zmniejszBieg() {
        if (!sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie mozna zmienic biegu bez sprzegla!");
        }
        if (aktualnePrzelozenie == 1) aktualnePrzelozenie = -1;
        else if (aktualnePrzelozenie > 1) aktualnePrzelozenie--;
    }

    public int getAktualnyPrzelozenie() {
        return aktualnePrzelozenie;
    }
}
