import java.util.Scanner;

public class CálculoIMC {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu peso, fella: ");
        double peso;
        peso = leitor.nextDouble();
        System.out.println("Digite sua altura, puto: ");
        double altura;
        altura = leitor.nextDouble();

        double imc = peso / altura * altura;
        System.out.println("Seu IMC é " + imc);

        if (imc < 18.5)
            System.out.println("Você está abaixo do peso");
        else if (imc < 25)
            System.out.println("Peso normal, parabéns pelo mínimo");
        else if (imc < 30)
            System.out.println("Você está no Sobrepreso, gordinho");
        else if (imc < 35)
            System.out.println("Você está Obesidade I, gordo");
        else if (imc < 39.9)
            System.out.println("Você está Obesidade II, gordão");
        else
            System.out.println("Obesidade III, Imensidão");

    }
}
