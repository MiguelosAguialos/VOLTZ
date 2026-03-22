package br.com.fiap.model;

public class Criptoativo extends EntidadeBase {
    private Double evolucao;
    private Long id_carteira;

    public Criptoativo() {}

    public Criptoativo(Long id, String nome, Double evolucao, Long id_carteira) {
        super(id, nome);
        this.evolucao = evolucao;
        this.id_carteira = id_carteira;
    }

    public Long getId_carteira() {return id_carteira; }
    public void setId_carteira(Long id_carteira) {this.id_carteira = id_carteira; }


    public Double getEvolucao() { return evolucao; }
    public void setEvolucao(Double evolucao) { this.evolucao = evolucao; }

    @Override
    public void exibirInfo() {
        System.out.println("Criptoativo: " + nome + " | Evolução: " + evolucao + "%");
    }

    @Override
    public String toString() {
        return "Criptoativo{nome = '" + nome + "', evolução = " + evolucao + "%}";
    }

}
