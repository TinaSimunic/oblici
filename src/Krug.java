public class Krug extends Oblik {
    private final double polumjer;

    public Krug(String naziv, double polumjer) {
        super(naziv);
        if (!(polumjer > 0)) {
            throw new IllegalArgumentException("Polumjer mora biti pozitivan.");
        }
        this.polumjer = polumjer;
    }

    public double getPolumjer() {
        return polumjer;
    }

    public double promjer() {
        return 2 * polumjer;
    }

    @Override
    public double povrsina() {
        return Math.PI * polumjer * polumjer;
    }

    @Override
    public double opseg() {
        return 2 * Math.PI * polumjer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Krug)) return false;
        Krug drugi = (Krug) o;
        return Double.compare(polumjer, drugi.polumjer) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(polumjer);
    }

    @Override
    public String toString() {
        return "Krug[naziv=" + getNaziv() + ", r=" + polumjer + "]";
    }
}
