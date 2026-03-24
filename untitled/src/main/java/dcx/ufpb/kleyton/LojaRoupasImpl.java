package dcx.ufpb.kleyton;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class LojaRoupasImpl implements LojaRoupas {

    private Map<String, Roupa> roupas;
    private GravadorDeDados gravador;

    public LojaRoupasImpl() {
        gravador = new GravadorDeDados();
        try {
            roupas = gravador.recuperar();
        } catch (IOException e) {
            roupas = new HashMap<>();
        }
    }

    @Override
    public void cadastrarRoupa(Roupa roupa) throws IOException {
        roupas.put(roupa.getCodigo(), roupa);
        gravador.salvar(roupas);
    }

    @Override
    public Roupa pesquisarPorCodigo(String codigo) {
        return roupas.get(codigo);
    }

    // STREAM 1
    @Override
    public List<Roupa> pesquisarPorNome(String nome) {
        return roupas.values().stream()
                .filter(r -> r.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public void removerRoupa(String codigo) throws IOException {
        roupas.remove(codigo);
        gravador.salvar(roupas);
    }

    @Override
    public List<Roupa> listarTodas() {
        return new ArrayList<>(roupas.values());
    }

    // STREAM 2
    @Override
    public List<Roupa> listarPorPreco(double precoMin) {
        return roupas.values().stream()
                .filter(r -> r.getPreco() >= precoMin)
                .sorted(Comparator.comparing(Roupa::getPreco))
                .collect(Collectors.toList());
    }

    @Override
    public void atualizarEstoque(String codigo, int quantidade) throws IOException {
        Roupa r = roupas.get(codigo);
        if (r != null) {
            r.setEstoque(quantidade);
            gravador.salvar(roupas);
        }
    }
}