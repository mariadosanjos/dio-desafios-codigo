/* Desafio 3 
Sua tia Gertrudes é uma leitora assídua. E ela gostaria de ter um aplicativo que dissesse para ela, de acordo com o número de páginas de um livro, quanto tempo ela levaria para ler lendo apenas 3 páginas por dia. Como você está aprendendo Java, você se disponibilizou para ajudá-la com esse desenvolvimento.
- A entrada será o número de páginas de um determinado livro
- A saída deverá ser quanto tempo ela vai levar para ler esse livro
*/

import java.util.Scanner;

public class Desafio3 {

    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite o número de páginas do livro: ");
        int paginas = leitor.nextInt();
        int paginasLidas = 3;
        int dias = paginas / paginasLidas;
        if (paginas % paginasLidas != 0) {
            dias++;
        }
        System.out.println("A tia Gertrudes levará " + dias + " dias para ler o livro.");
        leitor.close();
    }
}
