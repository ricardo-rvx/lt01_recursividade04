/*Crie uma função recursiva que exiba o total de elementos nega�vos de um vetor de inteiros, de N
posições, passado como parâmetro:
O código deve trazer como comentários:
A condição de parada
Como escrever a função para o termo n em função do termo anterior*/
package view;

import controller.OpController;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OpController op = new OpController();
        int tamanho = sc.nextInt(), qtd=0;
        int [] vetor = new int[tamanho];
        for (int i=0; i<tamanho; i++){
            vetor[i] = sc.nextInt();
        }
        qtd = op.qtdElementoNegativos(vetor,tamanho,qtd);
        System.out.println(qtd);
    }
}
