import java.util.ArrayList;
import java.util.Scanner;

public class Servicos {
    public int  opcao() {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Adicionar Livro");
        System.out.println("2 - Listar Livros");
        System.out.println("3 - Emprestimo de Livro");
        System.out.println("4 - Devolver Livro");
        System.out.println("5 - Excluir Livro");
        System.out.println("6 - Sair");
        System.out.println();

        int opcao = scanner.nextInt();
        scanner.nextLine();
        
        return opcao;
    }   

    public Livro adicionarLivro(int id) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o título do livro:");
        String titulo = scanner.nextLine();
        System.out.println("Digite o autor do livro:");
        String autor = scanner.nextLine();
        System.out.println("Digite o ano de publicação do livro:");
        int ano = scanner.nextInt();
        System.out.println();
        System.out.println("Livro adicionado com sucesso!");
        

        Livro livro = new Livro(id, titulo, autor, ano);
        return livro;
    }
    
    public void listarLivros(ArrayList<Livro> livros) {
        if (livros.isEmpty()) {
            System.out.println();
            System.out.println("Nenhum livro cadastrado.");
            return;
        } else {
            for (int i = 0; i < livros.size(); i++) {
                System.out.println(livros.get(i).toString());
            }
        }
        System.out.println();
    }

    public void emprestarLivro(ArrayList<Livro> livros, int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                if (livro.isDisponivel()) {
                    livro.setDisponivel(false);
                    System.out.println();
                    System.out.println("Livro emprestado com sucesso: " + livro.getTitulo());
                } else {
                     System.out.println("Livro ja foi emprestado!");
                    return;
                }
            } else {
                System.out.println("Livro com ID " + id + " não encontrado");
            }
        }
    }

    public void devolverLivro(ArrayList<Livro> livros, int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                if (livro.isDisponivel()) {
                    livro.setDisponivel(true);
                    System.out.println("Livro devolvido com sucesso: " + livro.getTitulo());
                    System.out.println();
                } else {
                    System.out.println("O livro "+ livro.getTitulo() + " não está emprestado!");
                }
                return;
            } else {
                System.out.println("Livro com ID " + id + " não encontrado");
            }
        }
    }

    public void removerLivro(ArrayList<Livro> livros, int id) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getId() == id) {
                System.out.println();
                System.out.println("Livro removido com sucesso: " + livros.get(i).getTitulo());
                System.out.println();
                livros.remove(i);
                return;
            } else {
                System.out.println("Livro com ID" + livros.get(i).getId() + " não encontrado!");
            }
        }
    }
}
