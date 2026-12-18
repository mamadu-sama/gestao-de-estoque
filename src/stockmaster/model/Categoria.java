package stockmaster.model;

public class Categoria {
    private String nome;

    public Categoria(String nome) {
        this.nome = nome.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public String getNome() { return nome; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Categoria)) return false;
        Categoria outra = (Categoria) obj;
        return nome.equals(outra.nome);
    }

    @Override
    public int hashCode() { return nome.hashCode(); }
}
