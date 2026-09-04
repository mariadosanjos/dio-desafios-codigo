/* Desafio 4
Uma lojinha de doces tem muitos clientes por ser ao lado de uma escola. Para aumentar as vendas o dono resolveu colocar uma máquina onde os clientes, principalmente as crianças que estão muito acostumadas com a tecnologia, poderiam colocar suas moedas e receber dois doces aleatórios. Cada 1 real irá render 2 doces aleatórios.
- A entrada será a quantidade de dinheiro que cada cliente, um por vez, possui.
- A saída deverá ser a quantidade de doces que cada cliente conseguiu obter. */

import java.util.Scanner;

public class Desafio4 {

    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite a quantidade de dinheiro que você possui: ");
        int dinheiro = leitor.nextInt();
        int docesPorCadaReal = 2;
        int quantidadeDoces = dinheiro * docesPorCadaReal;
        System.out.println("Você conseguiu obter " + quantidadeDoces + " doces.");

        leitor.close();
    }

}
