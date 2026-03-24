package dcx.ufpb.kleyton;

import java.io.IOException;

public class LojaRoupasTest {

    public static void main(String[] args) {

        LojaRoupas loja = new LojaRoupasImpl();

        try {
            loja.cadastrarRoupa(new Roupa("1", "Camiseta", "M", 49.90, 10));
            loja.cadastrarRoupa(new Roupa("2", "Calça Jeans", "G", 120.00, 5));
            loja.cadastrarRoupa(new Roupa("3", "Short", "P", 70.00, 8));

            System.out.println("Buscar por código:");
            System.out.println(loja.pesquisarPorCodigo("1"));

            System.out.println("\nBuscar por nome:");
            System.out.println(loja.pesquisarPorNome("cam"));

            System.out.println("\nTodas as roupas:");
            System.out.println(loja.listarTodas());

            System.out.println("\nRoupas acima de 60:");
            System.out.println(loja.listarPorPreco(60));

            loja.atualizarEstoque("1", 20);
            loja.removerRoupa("2");

            System.out.println("\nApós alterações:");
            System.out.println(loja.listarTodas());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}