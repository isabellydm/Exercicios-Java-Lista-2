import java.util.Scanner;

class Ex2_1 {

public static void main (String[] args){

    double raio;
    double volume;

    Scanner s = new Scanner(System.in);

    System.out.println("Informe o raio: ");
    raio = s.nextDouble();
    volume = 4/3 * Math.PI * Math.pow(raio, 3);
    System.out.println("Volume da esfera: " + volume);

}
}