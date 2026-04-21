package org.example;

import java.util.concurrent.Semaphore;

public class JavaServer {
    private int id;
    private Veiculo[] esteira = new Veiculo[20];
    private int cabeca = 0;
    private int cauda = 0;

    private Semaphore mutex = new Semaphore(1);
    private Semaphore itensDisponiveis = new Semaphore(0);
    private Semaphore vagasLivres = new Semaphore(20);

    public JavaServer(int id) {
        this.id = id;
    }

    public void receberDaFabrica(Veiculo v) throws InterruptedException {
        vagasLivres.acquire();
        mutex.acquire();

        v.idLoja = this.id;
        v.posicaoLoja = cauda;
        esteira[cauda] = v;
        cauda = (cauda + 1) % 20;

        System.out.println("[LOG RECEBIMENTO LOJA " + id + "] Veiculo " + v.id + " na posição " + v.posicaoLoja);

        mutex.release();
        itensDisponiveis.release();
    }

    public Veiculo venderParaCliente() throws InterruptedException {
        itensDisponiveis.acquire();
        mutex.acquire();

        Veiculo v = esteira[cabeca];
        cabeca = (cabeca + 1) % 20;

        System.out.println("[LOG VENDA LOJA " + id + "] Veiculo " + v.id + " entregue ao cliente");

        mutex.release();
        vagasLivres.release();
        return v;
    }
}