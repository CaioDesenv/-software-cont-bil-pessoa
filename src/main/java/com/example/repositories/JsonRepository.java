package com.example.repositories;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class JsonRepository<T> {
    protected final ObjectMapper mapper;
    protected final String fileName;
    protected final Class<T> entityClass;
    protected final String dataDirectory = "data";

    protected JsonRepository(String fileName, Class<T> entityClass) {
        this.fileName = fileName;
        this.entityClass = entityClass;
        this.mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        createDataDirectoryIfNotExists();
    }

    private void createDataDirectoryIfNotExists() {
        try {
            Files.createDirectories(Paths.get(dataDirectory));
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível criar o diretório de dados", e);
        }
    }

    protected String getFilePath() {
        return dataDirectory + File.separator + fileName;
    }

    protected void saveToFile(T data) {
        try {
            mapper.writeValue(new File(getFilePath()), data);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar dados no arquivo " + fileName, e);
        }
    }

    protected T loadFromFile() {
        Path path = Paths.get(getFilePath());
        if (!Files.exists(path)) {
            return null;
        }
        try {
            return mapper.readValue(path.toFile(), entityClass);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler dados do arquivo " + fileName, e);
        }
    }
}