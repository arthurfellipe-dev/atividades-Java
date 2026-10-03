import java.util.Objects;

public class Livro implements Produto {
    protected int id;
    protected String titulo;
    protected String autor;
    protected int valor;

    public Livro(int id, String titulo, String autor, int valor) {
        this.setId(id);
        this.titulo = titulo;
        this.autor = autor;
        this.valor = valor;
    }

    public void setId(int id) {
        if(id >= 1)
            this.id = id;
    }


    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public int getValor() {
        return this.valor;
    }

    @Override
    public int compareTo(Produto o) {
        return this.titulo.compareTo(o.getTitulo());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Livro livro)) return false;
        return Objects.equals(titulo, livro.titulo) && Objects.equals(autor, livro.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", valor=" + valor +
                '}';
    }
}
