package symulator;

public class Samochod {
    private static final double WSPOLCZYNNIK_PREDKOSCI = 0.001;

    private String nrRejestracyjny;
    private String model;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;

    public Samochod() {
        this(new Silnik(), new SkrzyniaBiegow(), new Pozycja());
    }

    // skladanie samochodu z gotowych komponentow
    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return skrzynia.getSprzeglo();
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    // zatrzymuje silnik i zeruje bieg
    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
    }

    // predkosc = wspolczynnik * obroty * bieg
    public double getPredkosc() {
        return WSPOLCZYNNIK_PREDKOSCI * silnik.getObroty() * skrzynia.getAktualnyBieg();
    }

    // jeden krok symulacji w strone celu
    public void jedz(double dt, Pozycja cel) {
        pozycja.przemiesc(dt, getPredkosc(), cel);
    }

    // aktualny stan samochodu: silnik, bieg, sprzeglo, predkosc, pozycja
    public String getStan() {
        return "Silnik: " + silnik.getObroty() + " obr/min, "
                + "bieg: " + skrzynia.getAktualnyBieg() + ", "
                + "sprzeglo: " + (getSprzeglo().getStanSprzegla() ? "wcisniete" : "zwolnione") + ", "
                + "predkosc: " + getPredkosc() + ", "
                + pozycja.getPozycja();
    }
}
