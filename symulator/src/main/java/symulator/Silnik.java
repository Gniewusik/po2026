package symulator;

public class Silnik extends Komponent {
    private int maxObroty = 6000;
    private int obroty;

    public int getObroty() {
        return this.obroty;
    }

    public void uruchom() {
        this.obroty = 1000;
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    // obroty zawsze w zakresie 0 ... maxObroty
    public void zwiekszObroty(int ile) {
        this.obroty += ile;
        if (this.obroty > maxObroty) this.obroty = maxObroty;
    }

    public void zmniejszObroty(int ile) {
        this.obroty -= ile;
        if (this.obroty < 0) this.obroty = 0;
    }
}
