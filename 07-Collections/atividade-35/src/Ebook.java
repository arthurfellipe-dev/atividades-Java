public class Ebook extends Livro {
    private String link;

    public Ebook(int id, String titulo, String autor, int valor, String link) {
        super(id, titulo, autor, valor);
        this.link = link;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    @Override
    public String toString() {
        return "Ebook{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", valor=" + valor +
                ", link='" + link  +
                '}';
    }
}
