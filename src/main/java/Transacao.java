import java.util.*;
import java.util.stream.*;

class Transacao {
    String nomeCliente;
    String tipoTransacao;
    double valor;

    public Transacao(String nomeCliente, String tipoTransacao, double valor) {
        this.nomeCliente = nomeCliente;
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getTipoTransacao() {
        return tipoTransacao;
    }

    public double getValor() {
        return valor;
    }
}

