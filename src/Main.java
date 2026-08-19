import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //tipos primitivos de dados

        //inteiros
        byte inteiro1;
        short inteiro2;
        int inteiro3 = 20; //principal
        long inteiro4;

        //reais
        float real1;
        double real2 = 45.7;

        //literais
        char letra = 'a';

        //booleano
        boolean boolean1 = true;

        //tipos avançados de dados
        String nome1 = "José da Silva";

        //saída de dados com println
        System.out.println(nome1);
        System.out.println(inteiro3);
        System.out.println(real2);
        System.out.println(letra);

        //entrada de dados com a classe Scanner
        Scanner meuTeclado = new Scanner(System.in);
        System.out.println("Sistema de controle de entrada");
        System.out.print("Informe a idade: ");
        int idade = meuTeclado.nextInt();
        System.out.println("Idade informada: " + idade);

        //a partir daqui, eu quero verificar se o usuário é maior de idade.
        //caso positivo, ele pode entrar no evento, caso negativo, não pode entrar
        if(idade >= 18){
            System.out.println("Pode entrar no evento!");
        }else{
            System.out.println("Não pode entrar no evento!");
        }

        //verificação de salário mínimo
        System.out.println("Informe o salário: ");
        float salario = meuTeclado.nextFloat();
        //informar se ele recebe mais, menos ou igual ao salário mínimo
        if(salario > 1621){
            System.out.println("Ganha mais que um salário mínimo");
        }else if(salario == 1621){
            System.out.println("Ganha um salário mínimo");
        }else{
            System.out.println("Ganha menos que um salário mínimo!");
        }

        //verificação de nome
        System.out.println("Informe o seu nome: ");
        meuTeclado.nextLine();
        String nome = meuTeclado.nextLine();
        if(nome.equals("Maria")){ //método para comparação de strings
            System.out.println("Bem vinda, Maria!");
        }else{
            System.out.println("O nome informado foi: " + nome);
        }

        //outros métodos para comparação de strings:
        //equalsIgnoreCase //MARIA é igual a maria - ignora caixa alta e caixa baixa
        //isEmpty //verifica se a String está vazia
        //isBlank //verifica se a string está vazia, inclusive considerando espaços
        //contains //verifica se uma string está contida dentro de outra string
    }
}