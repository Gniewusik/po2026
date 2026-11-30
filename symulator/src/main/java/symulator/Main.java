package symulator;

public class Main {
    public static void main(String[] args) {
        Samochod auto1 = new Samochod();
        Pozycja cel = new Pozycja(10, 5);
        double dt = 0.1;

        auto1.wlacz();
        auto1.skrzynia.getSprzeglo().wcisnij();
        auto1.skrzynia.zwiekszBieg();
        auto1.skrzynia.getSprzeglo().zwolnij();
        auto1.silnik.zwiekszObroty(2000);

        while (true) {
            auto1.jedz(dt, cel);
            System.out.println(auto1.pozycja.getPozycja());
            if (auto1.pozycja.getX() == cel.getX() && auto1.pozycja.getY() == cel.getY()) break;
        }

        // proba zmiany biegu bez sprzegla -> wyjatek
        try {
            auto1.skrzynia.zwiekszBieg();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
