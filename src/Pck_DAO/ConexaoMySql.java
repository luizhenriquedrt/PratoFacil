package Pck_DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ConexaoMySql {

    Connection oConexao;

    private static final Properties PROPS = carregarPropriedades();

    private static Properties carregarPropriedades() {
        Properties props = new Properties();
        Path caminhoArquivo = Path.of("config.properties");

        try (InputStream in = Files.newInputStream(caminhoArquivo)) {
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar config.properties. Copie config.properties.example para config.properties e preencha os dados.", e);
        }

        return props;
    }

    public Connection conectar() throws SQLException {
        String url = PROPS.getProperty("db.url");
        String usuario = PROPS.getProperty("db.user");
        String senha = PROPS.getProperty("db.password");

        if (url == null || usuario == null || senha == null) {
            throw new IllegalStateException("Chaves db.url, db.user ou db.password ausentes em config.properties.");
        }

        oConexao = DriverManager.getConnection(url, usuario, senha);
        return oConexao;
    }

}

