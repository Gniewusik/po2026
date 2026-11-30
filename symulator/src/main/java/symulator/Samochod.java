package symulator;

public class Samochod extends Silnik {
    private int stanWlaczenia;
    private String nrRejest;
    private String model;
    private int predkoscMax;

    private static final double A = 0.001;

    Silnik silnik = new Silnik();
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();
    Pozycja pozycja = new Pozycja();

    void wlacz() {
        silnik.uruchom();
    }

    void wylacz() {
        silnik.zatrzymaj();
    }

    // V = A * obroty * przelozenie
    double getPredkosc() {
        return A * silnik.getObroty() * skrzynia.getAktualnyPrzelozenie();
    }

    // jeden krok symulacji w strone celu
    void jedz(double dt, Pozycja cel) {
        pozycja.przemiesc(dt, getPredkosc(), cel);
    }
}
