/* Quarto Desafio
Você levou sua namorada na incrível rede de lanchonetes Dc Monalds e ficou maravilhado como aquele lanche era gostoso. Porém, ficou horrorizado como algumas coisas no aplicativo do cardápio estavam erradas. Então, você se ofereceu para ajudá-los com seus conhecimentos de programação. Ao conversar com o gerente, ele te explicou que a vontade da lanchonete era criar um menu com os nomes dos ingredientes formando o lanche, como no exemplo abaixo:

Pao
Presunto
Carne
Pao

Ajude o restaurante a programar isso.
- A entrada serão os ingredientes que compõem o lanche. (separados por ponto e vírgula)
- A saída deverá ser o lanche montado com as palavras que definem os ingredientes.
*/

import java.util.Scanner;

public class QuartoDesafio {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String ingredientes = leitor.next();
        String listaIngredientes[] = new String[3];

        listaIngredientes = ingredientes.split(";");
        for (String ingrediente : listaIngredientes) {
            System.out.println(ingrediente);
        }
        leitor.close();
    }
}
