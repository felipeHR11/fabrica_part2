package org.example;

import java.io.Serializable;

public class Veiculo implements Serializable {
    public int id;
    public String cor;
    public String tipo;
    public int idEstacao;
    public int idFuncionario;
    public int posicaoEsteiraFabrica;
    public int idLoja;
    public int posicaoLoja;

    public Veiculo(int id, String cor, String tipo, int idEstacao, int idFuncionario, int posFabrica) {
        this.id = id;
        this.cor = cor;
        this.tipo = tipo;
        this.idEstacao = idEstacao;
        this.idFuncionario = idFuncionario;
        this.posicaoEsteiraFabrica = posFabrica;
    }

    @Override
    public String toString() {
        return "Veiculo ID: " + id + " [" + cor + " | " + tipo + "] Estação: " + idEstacao;
    }
}