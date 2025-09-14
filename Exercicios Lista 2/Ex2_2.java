import java.util.Scanner;

class Ex2_2 {

    public static void main(String[] args) {

        double matricula;
        double horas;
        double valor;
        String mes;
        double salario;
        double horas_extras;

        Scanner s = new Scanner(System.in);

        System.out.println("Forneça as informações a seguir: ");
        System.out .println("Matrícula do funcionário: ");
        matricula = s.nextDouble();
        System.out.println("Número de horas trabalhadas: ");
        horas = s.nextDouble();
        System.out.println("Valor que recebe por hora trabalhada: ");
        valor = s.nextDouble();
        System.out.println("A que mês se referem as informações fornecidas: ");
        mes = s.next();
        salario = horas * valor;
        horas_extras = horas - 200;
        
        System.out.println("Resultado: ");
        if (horas <= 200){
            salario = horas * valor;
        } else if (horas > 200) {
            System.out.println("Fez " + horas_extras + " horas extras!");
            salario = horas * valor * 1.5;
        }

        System.out.println("Matrícula: " + matricula);
        System.out.println("Horas trabalhadas: " + horas);
        System.out.println( "Mês: " + mes);
        System.out.println( "Salário total: " + salario);

    }
}