package dcx.ufpb.kleyton;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class GravadorDeDados {

    private final String arquivo = "dados_loja.dat";

    public void salvar(Map<String, Roupa> roupas) throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(arquivo));
        out.writeObject(roupas);
        out.close();
    }

    public Map<String, Roupa> recuperar() throws IOException {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo));
            return (Map<String, Roupa>) in.readObject();
        } catch (FileNotFoundException e) {
            return new HashMap<>();
        } catch (ClassNotFoundException e) {
            throw new IOException(e);
        }
    }
}