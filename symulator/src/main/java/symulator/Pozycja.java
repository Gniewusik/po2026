package symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void aktualizujPozycje(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // przesuwa te pozycje w strone celu o droge V * dt
    public void przemiesc(double dt, double V, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double droga = V * dt;

        if (odleglosc <= droga) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += dx / odleglosc * droga;
            this.y += dy / odleglosc * droga;
        }
    }

    public String getPozycja() {
        return "Pozycja: (" + x + "," + y + ")";
    }
}
