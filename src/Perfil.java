public class Perfil {

    String nome;
    int idade;
    String sobreMim;

    void exibeDados() {
        System.out.println("========== SOBRE MIM ==========");
        System.out.println("Meu nome é: " + nome);
        System.out.println("Tenho: " + idade + " anos");
        System.out.println("Sobre mim: " + sobreMim);
    }
}
