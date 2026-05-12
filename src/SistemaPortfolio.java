import java.util.Scanner;

public class SistemaPortfolio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        Perfil perfil = new Perfil();
        perfil.nome = "Seunome";
        perfil.idade = 0;
        perfil.sobreMim = "Fale sobre você, suas stacks e seus projetos.";

        Contato contato = new Contato();
        contato.telefone = "+55 (99) 99999-9999";
        contato.email = "seuemail@gmail.com";
        contato.gitHub = "perfil.github.io";
        contato.linkedin = "linkedin.seunome-sobrenome.com.br";
        contato.instagram = "@seuuser";

        Projeto projeto = new Projeto();
        projeto.nomeProjeto = "Jogo de Adivinhação";
        projeto.sobreProjeto = "Este é um jogo de adivinhação, onde você escolhe um número de 1 a 100." +
                "Temos dicas se o número digitado é menor ou maior, caso você informe um número negativo, ou fora dos padrões pedidos, o programa informa erro." +
                "O jogo não tem um layout, mas é para treino de Lógica.";
        projeto.tecnologiaUsada = "Java 17";
        projeto.situacao = "Projeto Finalizado!!";

        Projeto projeto2 = new Projeto();
        projeto2.nomeProjeto = "Sistema de Banco";
        projeto2.sobreProjeto = "Este é um sistema de Banco, com informação do cliente, opções para transferência, recebimento e consulta de saldo." +
                "Ele é um programa também sem layout, apenas para treinamento de lógica.";
        projeto2.tecnologiaUsada = "Java";
        projeto2.situacao = "Projeto em andamento!!";

        while (opcao !=5){
            System.out.println("\n---------- BEM-VINDO ----------");
            System.out.println("1- Ver Perfil.");
            System.out.println("2- Ver Contatos.");
            System.out.println("3- Ver projetos");
            System.out.println("4- Ver tudo.");
            System.out.println("5- Sair.");
            System.out.print("\nInforme a opção desejada: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    perfil.exibeDados();
                    break;

                case 2:
                    contato.exibeContato();
                    break;

                case 3:
                    projeto.exibeProjeto();
                    projeto2.exibeProjeto();
                    break;

                case 4:
                    perfil.exibeDados();
                    contato.exibeContato();
                    projeto.exibeProjeto();
                    projeto2.exibeProjeto();
                    break;

                case 5:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Escolha outra e tente novamente.");

            }
        }

        sc.close();
    }

}
