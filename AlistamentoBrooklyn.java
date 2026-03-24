import java.util.Scanner;

public class Alistamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome do(a) recruta: ");                    // SOLICITANDO NOME PARA O USUÁRIO //
        String nome = scanner.nextLine();                                         // COLETANDO NOME //
        System.out.println("Olá, " + nome + "!");                                 // RETORNANDO DADOS PARA O USUÁRIO //
        

        System.out.println("Digite o seu peso: ");                             // SOLICITANDO PESO PARA O USUÁRIO //
        double peso = scanner.nextDouble();                                      // COLETANDO PESO //
        System.out.println(("Seu peso é: " + peso + "kg"));                      // RETORNANDO DADOS PARA O USUÁRIO //
        

        if(peso < 50){
            System.out.println("Você está abaixo do peso ideal para o alistamento");
        }else if (peso >= 50 && peso <= 100){
            System.out.println("Você está dentro do peso ideal para o alistamento");
        }else{
            System.out.println("Você está acima do peso ideal para o alistamento");
        }

        scanner.close();
    }
}