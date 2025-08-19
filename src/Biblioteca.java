import java.util.ArrayList;
import java.util.Scanner;


public class Biblioteca {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Livro> livros = new ArrayList<>();
        
        Servicos servicos = new Servicos();
        boolean parar = false;
        int id;
        
        do {
            int opcao = servicos.opcao();

            int id_livro = 1;
            switch (opcao) {
                case 1:
                    livros.add(servicos.adicionarLivro(id_livro));
                    id_livro++;
                    break;
                case 2:
                    servicos.listarLivros(livros);
                    break;
                case 3:
                    System.out.println("Digite o ID do livro que você quer emprestado: ");
                    id = scanner.nextInt();
                    servicos.emprestarLivro(livros, id);
                    break;
                case 4:
                    System.out.println("Digite o ID do livro que você quer devolver: ");
                    id = scanner.nextInt();
                    servicos.devolverLivro(livros, id);
                    break;
                case 5:
                    System.out.println("Digite o ID do livro que você quer remover: ");
                    id = scanner.nextInt();
                    servicos.removerLivro(livros, id);
                    break;
                case 6:
                    System.out.println("Encerrando sistema...");
                    parar = true;
                    break;
            }
        } while (!parar);
    }
}
