package br.com.fiap.main;

import br.com.fiap.model.Criptoativo;
import br.com.fiap.model.Empresa;
import br.com.fiap.model.Role;
import br.com.fiap.model.User;
import br.com.fiap.dao.CriptoativoDao;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            CriptoativoDao dao = new CriptoativoDao();

            //INSERIR
            Criptoativo c1 = new Criptoativo(3L, "NFT", 5.2, 3L);
            dao.inserir(c1);

            //ATUALIZAR
            c1.setEvolucao(7.5);
            dao.atualizar(c1);

            //LISTAR
            List<Criptoativo> lista = dao.listar();

            for (Criptoativo c : lista) {
                System.out.println(c);
            }

            //EXCLUIR
            dao.excluir(3L);

            dao.fecharConexao();

        }catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {

            User user1 = new User(1L, "Victor", "victor@email.com", "123456", Role.Investidor, "token123");
            User user2 = new User(2L, "Maria", "maria@mail.com", "abcdef", Role.Admin, "tk987");

            Empresa empresa1 = new Empresa(1L, "CryptoPlus", "CryptoPlus LTDA", "00.000.000/0001-00",
                    new BigDecimal("50000.00"), new BigDecimal("100000.00"));

            Empresa empresa2 = new Empresa(2L, "ChainBlock", "ChainBlock SA", "11.111.111/0001-11",
                    new BigDecimal("30000.00"), new BigDecimal("80000.00"));

            Criptoativo btc = new Criptoativo(1L, "Bitcoin", 5.6, 1L);
            Criptoativo eth = new Criptoativo(2L, "Ethereum", 3.2, 2L);

            ArrayList<User> listaUsuarios = new ArrayList<>();
            listaUsuarios.add(user1);
            listaUsuarios.add(user2);

            ArrayList<Criptoativo> listaCriptos = new ArrayList<>();
            listaCriptos.add(btc);
            listaCriptos.add(eth);

            HashMap<Long, Empresa> mapaEmpresas = new HashMap<>();
            mapaEmpresas.put(empresa1.getId(), empresa1);
            mapaEmpresas.put(empresa2.getId(), empresa2);

            escreverArquivoTexto(listaUsuarios, listaCriptos, mapaEmpresas);

        } catch (Exception e) {
            System.out.println("Erro ao instanciar objetos: " + e.getMessage());
        }
    }



    public static void escreverArquivoTexto(
            ArrayList<User> listaUsuarios,
            ArrayList<Criptoativo> listaCriptos,
            HashMap<Long, Empresa> mapaEmpresas
    ) {

        String caminho = "dados_sistema.txt";

        try (FileWriter fw = new FileWriter(caminho, false)) {

            fw.write("===== USUÁRIOS =====\n");
            for (User u : listaUsuarios) fw.write(u.toString() + "\n");

            fw.write("\n===== CRIPTOATIVOS =====\n");
            for (Criptoativo c : listaCriptos) fw.write(c.toString() + "\n");

            fw.write("\n===== EMPRESAS =====\n");
            for (Empresa e : mapaEmpresas.values()) fw.write(e.toString() + "\n");

            fw.write("\n(Arquivo gerado automaticamente pelo sistema)\n");

            System.out.println("\nArquivo 'dados_sistema.txt' criado/atualizado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo: " + e.getMessage());
        }
    }
}
