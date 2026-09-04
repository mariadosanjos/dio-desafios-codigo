/* Desafio 5
A prefeitura de uma cidade A instalou uma câmera para verificar quem estava acima da velocidade permitida na rodovia da entrada da cidade. Porém, ela é uma cidade extremamente movimentada e a prefeitura não deu conta de enviar as multas necessárias para quem ultrapassasse a velocidade permitida de 60km/h.

O seu papel será o de criar um programa que verifique os dados recebidos da câmera e envie uma mensagem dizendo se o motorista será multado ou não.
- A entrada vai ser a velocidade do motorista.
- A saída será uma mensagem no console dizendo se o motorista foi multado ou não. */

import java.util.Scanner;

public class Desafio5 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite a velocidade do motorista: ");
        int velocidadeAtual = leitor.nextInt();

        int velocidadePermitida = 60;

        if (velocidadeAtual > velocidadePermitida) {
            System.out.println("Foi multado!");
        } else {
            System.out.println("Não foi multado.");
        }
        leitor.close();
    }
}
