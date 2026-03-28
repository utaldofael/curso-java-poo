import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        int selElemento;
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Escolha seu elemento: ");
        System.out.println("1- Fogo");
        System.out.println("2- Água");
        System.out.println("3- Terra");
        System.out.println("4- Ar");
        selElemento = scan.nextInt();

        switch (selElemento) {
            case 1:
                System.out.println("Você escolheu o elemento de Fogo!");
                break;
            case 2:
                System.out.println("Você escolheu o elemento de Água!");
                break;
            case 3:
                System.out.println("Você escolheu o elemento de Terra!");
                break;
            case 4:
                System.out.println("Você escolheu o elemento de Ar!");
                break;
            default:
                System.out.println("Você digitou errado");
                break;
        }
        scan.close();
    }
}
