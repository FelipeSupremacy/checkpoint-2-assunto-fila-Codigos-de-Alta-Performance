package fila;

import entities.Mensagem;

public class FilaMensagens {

    private Mensagem[] dados;
    private int inicio;
    private int fim;
    private int tamanho;

    public FilaMensagens(int capacidade) {
        dados = new Mensagem[capacidade];
        inicio = 0;
        fim = -1;
        tamanho = 0;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public boolean isFull() {
        return tamanho == dados.length;
    }

    public void enqueue(Mensagem valor) {
        if (isFull()) {
            System.out.println("Fila cheia!");
            return;
        }
        fim = (fim + 1) % dados.length;
        dados[fim] = valor;
        tamanho++;
    }

    public Mensagem dequeue() {
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return null;
        }
        Mensagem valor = dados[inicio];
        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return valor;
    }

    public Mensagem first() {
        if (isEmpty()) return null;
        return dados[inicio];
    }
}
