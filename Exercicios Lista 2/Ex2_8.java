import java.util.Scanner;

class Ex2_8 {

    public static void main(String[] args) {

        int idade_nadador;

        Scanner s = new Scanner(System.in);

        System.out.println("Informe a iadade do nadador");
        idade_nadador = s.nextInt();

        if (idade_nadador < 5) {
            System.out.println("Inválido");
        } else {
            if (idade_nadador >= 5 && idade_nadador <= 7 ) {
                System.out.println("Infantil A");
            } else if (idade_nadador >= 8 && idade_nadador <= 10 ) {
                System.out.println("Infantil B");  
             } else if (idade_nadador >= 11 && idade_nadador <= 13 ) {
                System.out.println("Juvenil A");
             } else if (idade_nadador >= 14 && idade_nadador <= 17 )
                System.out.println("Juvenil B");   
            else {
                System.out.println("Adulto");
            }
        }  
    }
}
    