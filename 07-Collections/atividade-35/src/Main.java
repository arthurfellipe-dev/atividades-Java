void main() {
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

    System.out.println("===Ordenado===");
    for(Livro livro : livros) {
        System.out.println(livro);
    }

    Collections.reverse(livros);

    System.out.println("===Reverso===");
    for(Livro livro : livros) {
        System.out.println(livro);
    }
}