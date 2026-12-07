package symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg; // 0 = luz
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        this(new Sprzeglo(), 5);
    }

    public SkrzyniaBiegow(Sprzeglo sprzeglo, int iloscBiegow) {
        this.sprzeglo = sprzeglo;
        this.iloscBiegow = iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    // bieg w gore (maks. iloscBiegow), tylko przy wcisnietym sprzegle
    public void zwiekszBieg() throws Exception {
        sprawdzSprzeglo();
        if (aktualnyBieg < iloscBiegow) aktualnyBieg++;
    }

    // bieg w dol (min. 0 = luz), tylko przy wcisnietym sprzegle
    public void zmniejszBieg() throws Exception {
        sprawdzSprzeglo();
        if (aktualnyBieg > 0) aktualnyBieg--;
    }

    // wylaczenie samochodu: bieg na luz, bez sprawdzania sprzegla
    public void zerujBieg() {
        aktualnyBieg = 0;
    }

    private void sprawdzSprzeglo() throws Exception {
        if (!sprzeglo.getStanSprzegla()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
    }
}
