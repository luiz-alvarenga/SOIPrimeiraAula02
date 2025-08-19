package controller;

public class OperacoesController {

    public OperacoesController() {
        super();
    }

    public void printText(String texto) {

        String[] vetorPalavras = texto.split(";"); //separa/divide as palavras e as coloca uma a uma nas posições do vetor.

        for(String palavra : vetorPalavras) {  //a variável "palavra" recebe a string contida em cada posição do vetorPalavras.
            System.out.println(palavra);
        }
    }
}
