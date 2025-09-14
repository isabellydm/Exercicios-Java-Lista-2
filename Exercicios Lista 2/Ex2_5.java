import java.util.Scanner;

class Ex2_5{

    public static void main(String[] args){

        int ano_atual;
        int ano_nascimento;

        Scanner s = new Scanner(System.in);

        System.out.println("Informe o ano atual em que estamos: ");
        ano_atual = s.nextInt();
        System.out.println("Informe o seu ano de nascimento: ");
        ano_nascimento = s.nextInt();
        System.out.println("Resultado se pode votar e tirar habilitação: ");

        if (ano_atual - ano_nascimento < 16) {
            System.out.println("Não pode votar e nem tirar habilitação!");
        } else if ((ano_atual - ano_nascimento >= 16) && (ano_atual - ano_nascimento < 18)) {
            System.out.println("Pode votar!");
        } else if (ano_atual - ano_nascimento >= 18) {
            System.out.println("Pode votar e tirar habilitação!");
        }

    }
}