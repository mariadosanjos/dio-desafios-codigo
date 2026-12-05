/* Quinto Desafio
No show da famosa banda Blue Cold Ice Cubes o vocalista, Antônio Queda, escolheu todas as pessoas que estavam na posição impar da fila para entrarem no camarote. Ele fez isso em diversos shows e as pessoas foram a loucura para competirem por essas posições. Você resolveu criar um programa para saber, de acordo com o número de pessoas na fila, quantas entrariam no camarote.
- A entrada será o tamanho da fila que aguardava para ver o show.
- A saída deve ser o número de pessoas que foram colocadas no camarote. (sem as aspas)
*/

import java.util.Scanner;

public class QuintoDesafio {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int tamanhoDaFila = leitor.nextInt();
        int pessoasNoCamarote = 0;

        pessoasNoCamarote = (tamanhoDaFila + 1) / 2;
        System.out.println(pessoasNoCamarote + " pessoas no camarote");

        leitor.close();
    }
}
