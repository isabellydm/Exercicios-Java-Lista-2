import java.util.Scanner;

class Ex2_3{

    public static void main(String[] args){

        double valor1;
        double valor2;
        double valor3;

        Scanner s = new Scanner (System.in);

        System.out.println("Informe três números diferentes: ");
        System.out.println("Valor 1: ");
        valor1 = s.nextDouble();
        System.out.println("Valor 2: ");
        valor2 = s.nextDouble();
        System.out.println("Valor 3: ");
        valor3 = s.nextDouble();
        System.out.println("Resultado dos números em ordem crescente: ");

        if (valor1 < valor2 && valor1 < valor3) {
    if (valor2 < valor3) {
        System.out.println(valor1 + " " + valor2 + " " + valor3);
    } else {
        System.out.println(valor1 + " " + valor3 + " " + valor2);
    }
    } else if (valor2 < valor1 && valor2 < valor3) {
    if (valor1 < valor3) {
        System.out.println(valor2 + " " + valor1 + " " + valor3);
    } else {
        System.out.println(valor2 + " " + valor3 + " " + valor1);
    }
    } else {
    if (valor1 < valor2) {
        System.out.println(valor3 + " " + valor1 + " " + valor2);
    } else {
        System.out.println(valor3 + " " + valor2 + " " + valor1);
    }
    }

    }
}