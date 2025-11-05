package estudo;
import java.util.Scanner;
public class prova2 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("digi50te a temperatura em °C: ");
        double celsius=  input.nextDouble();
        double fahrenheit= (celsius+9/5)+32;
        double kel= (celsius+273.15);
        System.out.println("Temperatura em celcius é:" + celsius + " °C");
        System.out.println("Temperatura em fahrenheit é: " + fahrenheit + " °F");
        System.out.println("Temperatura em kelvin é: " + kel  + " K");
    }
}
