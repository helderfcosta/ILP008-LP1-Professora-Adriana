package org.example.dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigBD {

    private final String url;

    public ConfigBD() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException(
                        "Arquivo db.properties não encontrado. Copie db.properties.example para "
                        + "src/main/resources/db.properties e preencha com os dados do Supabase.");
            }
            Properties prop = new Properties();
            prop.load(in);
            url = prop.getProperty("db.url");
            if (url == null || url.isBlank()) {
                throw new IllegalStateException("A chave db.url está vazia no db.properties.");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao ler db.properties: " + e.getMessage(), e);
        }
    }

    public String getUrl() {
        return url;
    }
}
