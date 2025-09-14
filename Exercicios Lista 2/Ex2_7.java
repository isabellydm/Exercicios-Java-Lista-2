import java.util.Scanner;

class Ex2_7 {

    public static void main(String[] args) {
        
        int mes;
        int mes_atual;

        Scanner s = new Scanner(System.in);

        System.out.println("Informe o mês atual: ");
        mes_atual = s.nextInt();
        System.out.println("Informe um mês do ano: ");
        mes = s.nextInt();
        System.out.println("Resultado: ");

        if (mes < 0 && mes > 12) {
            System.out.println("Valor Inválido!");
        } else {
        if (mes < mes_atual) {
                System.out.println("Mês já passou!");
        } else {
        if (mes == mes_atual) {
             System.out.println("Mês atual!");
        } else {
            System.out.println("Mês futuro!");
        }
         }
        }
    }
}