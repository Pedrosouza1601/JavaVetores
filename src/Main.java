import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Estruturas de Repeticao

        // WHILE - ENQUANTO

        // Enquanto o nome for diferente de Pedro
        // Eu pergunto novamente
        //NUNCA USAR == OU != PARA TEXTO

        String nome = "Fulano";

        // WHILE () {}
        //Enquanto o nome for diferente de Pedro
        while (!nome.equals("Pedro")) {
            System.out.println("Incorreto");
            System.out.println("Digite seu nome:");
            nome = sc.nextLine();
        }
        //NAO CRIAR UM LACO INFINITO


        //1

        Scanner sc2 = new Scanner(System.in);
        int senha = 1234;
        String resposta = null;
        while (senha != 123) {
            System.out.println("Incorreto");
            System.out.println("Digite sua senha:");
            senha = sc2.nextInt();
        }


        //2
        int j = 1;
        while (j <= 10) {
            System.out.println(j);
            j = j + 1;
        }

        //3

        Scanner sc3 = new Scanner(System.in);
        resposta = sc3.nextLine();

        do {
            System.out.println("Executando o processo...");
            System.out.println("Deseja executar o processo novamente? (s para sim)");
            resposta = sc3.nextLine();
        }
        while (resposta.equals("s") || resposta.equals("S"));
        {
            System.out.println("Processo encerrado.");
            sc3.nextLine();
        }

        // Mostrar os numeros de 1 a 10

        // WHILE
        int numero = 1;
        while (numero < 10) {
            System.out.println(numero);
            numero = numero + 1;
        }

        //DO/WHILE
        int numero2 = 2;
        do {
            System.out.println(numero2);
            numero2 = numero2 + 1;
        } while (numero2 <= 10);

        //FOR - PARA
        // Cria uma variavel i valendo 1

        //Exercicio 1
        for (int i = 1; i <= 10 ; i++) {
            System.out.println(i);
            System.out.println("Tempo!");

        }


        //Exercicio 2


        for (int numero3 = 1 ; numero3 <= 10 ; numero3 ++)  {
            System.out.println("5 X " + numero3 + " = " + (numero3 * 5));

        }

        for (int r = 10; r >= 1; r--) {
            System.out.println(r);

        }









    }
}