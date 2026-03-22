package br.com.fiap.model;

import java.math.BigDecimal;

public class Empresa extends EntidadeBase {
    private String razaoSocial;
    private String cnpj;
    private BigDecimal saldoDisponivel;
    private BigDecimal limiteOperacao;

    public Empresa() {}

    public Empresa(Long id, String nomeFantasia, String razaoSocial, String cnpj,
                   BigDecimal saldoDisponivel, BigDecimal limiteOperacao) {
        super(id, nomeFantasia);
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.saldoDisponivel = saldoDisponivel;
        this.limiteOperacao = limiteOperacao;
    }

    public String getRazaoSocial() { return razaoSocial; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public BigDecimal getSaldoDisponivel() { return saldoDisponivel; }
    public void setSaldoDisponivel(BigDecimal saldoDisponivel) { this.saldoDisponivel = saldoDisponivel; }

    public BigDecimal getLimiteOperacao() { return limiteOperacao; }
    public void setLimiteOperacao(BigDecimal limiteOperacao) { this.limiteOperacao = limiteOperacao; }

    @Override
    public void exibirInfo() {
        System.out.println("Empresa: " + nome + " | CNPJ: " + cnpj);
    }

    @Override
    public String toString() {
        return "Empresa{cnpj= " + cnpj + ", nome = '" + nome + "'}";
    }

}
