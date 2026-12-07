package symulator;

public class Silnik extends Komponent {
    public static final int OBROTY_JALOWE = 800;
    private static final int KROK_OBROTOW = 100;

    private int maxObroty = 5000;
    private int obroty;

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }

    public void uruchom() {
        obroty = OBROTY_JALOWE;
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    // zwieksza obroty o 100, ale nie powyzej maxObroty
    public void zwiekszObroty() {
        zwiekszObroty(KROK_OBROTOW);
    }

    public void zwiekszObroty(int ile) {
        obroty += ile;
        if (obroty > maxObroty) obroty = maxObroty;
    }

    // zmniejsza obroty o 100, ale nie ponizej obrotow jalowych (gdy silnik pracuje)
    public void zmniejszObroty() {
        zmniejszObroty(KROK_OBROTOW);
    }

    public void zmniejszObroty(int ile) {
        if (obroty == 0) return; // silnik wylaczony
        obroty -= ile;
        if (obroty < OBROTY_JALOWE) obroty = OBROTY_JALOWE;
    }
}
