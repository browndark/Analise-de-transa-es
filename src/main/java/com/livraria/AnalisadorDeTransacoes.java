package com.livraria;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AnalisadorDeTransacoes {
    public static void main(String[] args) {
        // Lista de transações
        List<Transacao> transacoes = Arrays.asList(
                new Transacao("João", "crédito", 1000.0),
                new Transacao("Maria", "débito", 200.0),
                new Transacao("José", "crédito", 1500.0),
                new Transacao("Ana", "débito", 300.0),
                new Transacao("Carlos", "crédito", 200.0),
                new Transacao("Lucia", "crédito", 500.0)
        );

        // 1. Filtrar transações do tipo "crédito"
        List<Transacao> transacoesCredito = transacoes.stream()
                .filter(t -> t.getTipoTransacao().equals("crédito"))
                .collect(Collectors.toList());

        // 2. Mapear para uma lista contendo apenas os valores das transações de crédito
        List<Double> valoresCredito = transacoesCredito.stream()
                .map(Transacao::getValor)
                .collect(Collectors.toList());

        // 3. Calcular o total das transações do tipo "crédito"
        double totalCredito = valoresCredito.stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        // 4. Imprimir o total de todas as transações "débito" e "crédito"
        double totalDebito = transacoes.stream()
                .filter(t -> t.getTipoTransacao().equals("débito"))
                .mapToDouble(Transacao::getValor)
                .sum();

        System.out.println("Total de transações crédito: R$" + totalCredito);
        System.out.println("Total de transações débito: R$" + totalDebito);
    }
}