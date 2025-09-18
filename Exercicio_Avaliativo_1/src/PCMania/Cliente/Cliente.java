package PCMania.Cliente;

import PCMania.Computador.Computador;

public class Cliente {

    private String nome;
    private long cpf;
    public Computador[] computadores;

    public Cliente(String nome, long cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.computadores = new Computador[10];
    }

    public float calculaTotalCompra() {
        float total = 0;
        for (Computador computador : computadores) {
            if (computador != null) {
                total += computador.getPreco();
            }
        }
        return total;
    }

    public String getNome() {
        return nome;
    }

    public long getCpf() {
        return cpf;
    }
}
