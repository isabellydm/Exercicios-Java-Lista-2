import java.util.Scanner;

class Ex2_9 {

    public static void main(String[] args) {
        
        double valor_total;
        int codigo;

        Scanner s = new Scanner(System.in);

        System.out.println("Informe o valor total da compra: ");
        valor_total = s.nextDouble();
        System.out.println("Informe o código da condição de pagamento: ");
        codigo = s.nextInt();

        if (codigo == 1) {
            System.out.println("Total a ser pago a vista: " + (valor_total - valor_total * 10 / 100) + " Quantidade de parcelas: 1");
        } else if (codigo == 2) {
             System.out.println("Total a ser pago a prazo: " + (valor_total - valor_total * 8 / 100) + " Quantidade de parcelas: 1 " + "Valor por parcela: " + (valor_total - valor_total * 8 / 100));
        } else if (codigo == 3) {
                 System.out.println("Total a ser pago a prazo: " + valor_total + " Quantidade de parcelas: 5 " + "Valor por parcela: " + valor_total / 5);
             } else if ( codigo == 4) {
                  System.out.println("Total a ser pago a prazo: " + (valor_total + valor_total * 5 / 100 ) + " Quantidade de parcelas: 10 " + "Valor por parcela: " + (valor_total + valor_total * 5 / 100) / 10);
             }
        }

    }