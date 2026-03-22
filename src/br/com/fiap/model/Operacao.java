package br.com.fiap.model;

import java.math.BigDecimal;

public class Operacao {
    private Boolean status;
    private Integer qtd;
    private BigDecimal valor;
    private Tipo tipo;

    public Operacao() {}

    public Operacao(Boolean status, Integer qtd, BigDecimal valor, Tipo tipo) {
        this.status = status;
        this.qtd = qtd;
        this.valor = valor;
        this.tipo = tipo;
    }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }

    public Integer getQtd() { return qtd; }
    public void setQtd(Integer qtd) { this.qtd = qtd; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }
}
