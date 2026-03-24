package dcx.ufpb.kleyton;

import java.io.IOException;
import java.util.List;

public interface LojaRoupas {

    void cadastrarRoupa(Roupa roupa) throws IOException;

    Roupa pesquisarPorCodigo(String codigo);

    List<Roupa> pesquisarPorNome(String nome);

    void removerRoupa(String codigo) throws IOException;

    List<Roupa> listarTodas();

    List<Roupa> listarPorPreco(double precoMin);

    void atualizarEstoque(String codigo, int quantidade) throws IOException;
}