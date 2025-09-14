import java.util.Scanner;

class Ex2_6 {

    public static void main(String[] args){

        double valor1;
        double valor2;
        String operador;

        Scanner s = new Scanner(System.in);

        System.out.println("Informe dois valores: ");
        System.out.println("1° valor: ");
        valor1 = s.nextDouble();
        System.out.println("2° valor: ");
        valor2 = s.nextDouble();
        System.out.println("Informe um operador: ");
        operador = s.next();
        System.out.println("Calculo e resultado da expressão conforme o operador informado: ");

        if (!operador.equals("+")) if (operador.equals("-")) {
            System.out.println(valor1 + " - " + valor2 + " = " + (valor1 - valor2));
        } else if (operador.equals("*")) {
            System.out.println(valor1 + " * " + valor2 + " = " + (valor1 * valor2));
        } else if (operador.equals("/")) {
            System.out.println(valor1 + " / " + valor2 + " = " + (valor1 / valor2));
        } else {
            System.out.println("Símbolo inválido!"); 
        } else {
            System.out.println(valor1 + " + " + valor2 + " = " + (valor1 + valor2));
        }

    }
}