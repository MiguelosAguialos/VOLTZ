package br.com.fiap.model;

import java.math.BigDecimal;
import java.util.*;

public class Carteira {
    private Long idCarteira;
    private String nomeCarteira;
    private BigDecimal saldoTotal;
    private List<Operacao> operacoes;

    public Carteira() {
        this.operacoes = new ArrayList<>();
    }

    public Carteira(Long idCarteira, String nomeCarteira, BigDecimal saldoTotal) {
        this();
        this.idCarteira = idCarteira;
        this.nomeCarteira = nomeCarteira;
        this.saldoTotal = saldoTotal;
    }

    public Long getIdCarteira() { return idCarteira; }
    public void setIdCarteira(Long idCarteira) { this.idCarteira = idCarteira; }

    public String getNomeCarteira() { return nomeCarteira; }
    public void setNomeCarteira(String nomeCarteira) { this.nomeCarteira = nomeCarteira; }

    public BigDecimal getSaldoTotal() { return saldoTotal; }
    public void setSaldoTotal(BigDecimal saldoTotal) { this.saldoTotal = saldoTotal; }

    public List<Operacao> getOperacoes() { return operacoes; }


    public void adicionarSaldo(BigDecimal valor) {
        this.saldoTotal = this.saldoTotal.add(valor);
    }

    public void adicionarSaldo(double valor) {
        this.saldoTotal = this.saldoTotal.add(BigDecimal.valueOf(valor));
    }
}
