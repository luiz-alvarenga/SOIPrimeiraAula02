package view;
import controller.OperacoesController;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        OperacoesController m = new OperacoesController();
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite seu texto, separando as palavras por ';': ");
        String texto = scan.nextLine();

        m.printText(texto);
        
        scan.close();
    }
}
