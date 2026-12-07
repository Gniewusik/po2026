package symulator;

public class Main {
    public static void main(String[] args) {
        Samochod auto1 = new Samochod();
        Pozycja cel = new Pozycja(10, 5);
        double dt = 0.1;

        try {
            auto1.wlacz();
            auto1.getSprzeglo().wcisnij();
            auto1.getSkrzynia().zwiekszBieg();
            auto1.getSprzeglo().zwolnij();
            auto1.getSilnik().zwiekszObroty(2000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(auto1.getStan());

        while (true) {
            auto1.jedz(dt, cel);
            System.out.println(auto1.getPozycja().getPozycja());
            if (auto1.getPozycja().getX() == cel.getX() && auto1.getPozycja().getY() == cel.getY()) break;
        }

        System.out.println(auto1.getStan());

        // proba zmiany biegu bez sprzegla
        try {
            auto1.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
