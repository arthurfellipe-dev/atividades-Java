void main() {

    class LivroById implements Comparator<Produto>{
        @Override
        public int compare(Produto o1, Produto o2) {
           return Integer.compare(o1.getValor(), o2.getValor());
        }
    }

    List<Livro> livros = Arrays.asList(
       new Livro(1,"Memorias do Subsolo","Fiodor",12),
       new Livro(2,"Noites Brancas","Fiodor",32),
       new Livro(3,"Memorias do Subsolo","Fiodor",47),
       new Ebook(4,"Diario de um banana","Jonh",12,"www.exemplo.com.br")
    );

    System.out.println("===Normal===");
    for(Livro livro : livros) {
        System.out.println(livro);
    }

    Collections.sort(livros);

    System.out.println("===Por Titulo===");
    for(Livro livro : livros) {
        System.out.println(livro);
    }

    livros.sort(new LivroById());

    System.out.println("===Por Valor===");
    for(Livro livro : livros) {
        System.out.println(livro);
    }
}