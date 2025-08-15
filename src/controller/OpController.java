package controller;

public class OpController {
    public OpController(){
        super();
    }
    public int qtdElementoNegativos (int vetor[], int tamanho, int qtd){
        if(tamanho==0){ //condição de parada definida quando percorrido todo o vetor
            return qtd;
        }else{
            if(vetor[tamanho-1]%2!=0){
                qtd += 1;
            }
            return qtdElementoNegativos(vetor, tamanho-1,qtd); // condição de passada definido para percorrer ao longo do vetor reduzindo o valor da variavel "tamanho"
        }
    }
}
