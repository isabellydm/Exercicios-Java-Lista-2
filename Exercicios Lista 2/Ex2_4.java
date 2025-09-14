import java.util.Scanner;

class Ex2_4{

    public static void main(String[] args){

        double altura;
        double peso;
        String genero;
        double peso_ideal;

        Scanner s = new Scanner(System.in);

        System.out.println("Forneça as seguintes informações: ");
        System.out.println("Gênero: ");
        genero = s.next();
        System.out.println("Altura: ");
        altura  = s.nextDouble();
        System.out.println("Peso atual: ");
        peso  = s.nextDouble();

if (genero.equalsIgnoreCase("M")) { // masculino
    peso_ideal = (72.7 * altura) - 58;
} else { // feminino
    peso_ideal = (62.1 * altura) - 44.7;
}

System.out.println("Peso ideal: " + peso_ideal);

if (peso < peso_ideal) {
    System.out.println("Você está abaixo do peso ideal.");
} else if (peso == peso_ideal) {
    System.out.println("Você está exatamente no peso ideal.");
} else {
    System.out.println("Você está acima do peso ideal.");
}
        
        





















    }
}