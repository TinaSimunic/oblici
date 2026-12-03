public class Main {
    public static void main(String[] args) {
        Oblik[] oblici = {
            new Krug("kotač", 0.35),
            new Pravokutnik("vrata", 0.9, 2.0),
            new Pravokutnik("stol", 1.6, 0.8),
            new Kvadrat("pločica", 0.3),
            new Trokut("zastavica", 3, 4, 5),
            new Krug("tanjur", 0.12)
        };

        System.out.println("=== Oblici ===");
        for (Oblik o : oblici) {
            System.out.printf("%s | površina=%.2f | opseg=%.2f%n", o, o.povrsina(), o.opseg());
        }

        double ukupno = 0;
        for (Oblik o : oblici) {
            ukupno += o.povrsina();
        }
        System.out.printf("%nUkupna površina: %.2f%n", ukupno);

        Oblik najveci = oblici[0];
        for (Oblik o : oblici) {
            if (o.opseg() > najveci.opseg()) {
                najveci = o;
            }
        }
        System.out.printf("Najveći opseg: %s (%.2f)%n", najveci, najveci.opseg());

        System.out.println("\n=== Podaci specifični za vrstu ===");
        for (Oblik o : oblici) {
            if (o instanceof Krug k) {
                System.out.printf("Krug %s: promjer=%.2f%n", k.getNaziv(), k.promjer());
            } else if (o instanceof Pravokutnik p && !(o instanceof Kvadrat)) {
                System.out.printf("Pravokutnik %s: ležeći=%s%n", p.getNaziv(), p.jeLezeci() ? "da" : "ne");
            }
        }
    }
}
