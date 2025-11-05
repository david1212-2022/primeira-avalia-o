package estudo;
import java.util.Scanner;

public class prova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome;
        System.out.println("digite a primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.println("digite a segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.println("digite a terceira nota: ");
        double nota3 = sc.nextDouble();
        System.out.println("digite a quarta nota: ");
        double nota4 = sc.nextDouble();
        System.out.println("digite a quinta nota: ");
        double nota5 = sc.nextDouble();
        System.out.println("digite a sexta nota: ");
        double nota6 = sc.nextDouble();
        System.out.println("digite a sétima nota : ");
        double nota7 = sc.nextDouble();
        System.out.println("digite a oitava nota: ");
        double nota8 = sc.nextDouble();

        double primeirobimestre = (nota1 + nota2)/2;
        double segundobimestre = (nota3 + nota4)/2;
        double terceirobimestre = (nota5 + nota6)/2;
        double quartobimestre = (nota7 + nota8)/2;
        double primeirosemestre = primeirobimestre + segundobimestre;
        double segundosemestre = terceirobimestre + quartobimestre;

        double mediafinal = (primeirosemestre + segundosemestre) /2;

        System.out.println("primeiro bimestre : " + primeirobimestre);
        System.out.println("segundo bimestre : " + segundobimestre);
        System.out.println("terceiro bimestre : " + terceirobimestre);
        System.out.println("quarto bimestre :" + quartobimestre);
        System.out.println("primeiro semestre : " + primeirosemestre);
        System.out.println("segundo semestre : " + segundosemestre);
        System.out.println("a média final é :" + mediafinal);





    }


            }

