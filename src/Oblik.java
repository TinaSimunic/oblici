public abstract class Oblik {
    private final String naziv;

    public Oblik(String naziv) {
        if (naziv == null || naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv oblika ne smije biti null ni prazan.");
        }
        this.naziv = naziv;
    }

    public String getNaziv() {
        return naziv;
    }

    public abstract double povrsina();

    public abstract double opseg();
}
