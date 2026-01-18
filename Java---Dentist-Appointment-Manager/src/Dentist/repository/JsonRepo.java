package repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import domain.IdentifiableEntity;
import exception.ServiceException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JsonRepo<T extends IdentifiableEntity<Integer>> extends Repository<T> {
    private final String fileName;
    private final ObjectMapper mapper;
    private final Class<T> type;

    public JsonRepo(String fileName, Class<T> type) {
        this.fileName = fileName;
        this.type = type;
        this.mapper = new ObjectMapper();
        loadFromFile();
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        try {
            List<T> list = mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(List.class, type));

            super.elements.clear();
            for (T entity : list) {
                super.elements.put(entity.getID(), entity);
            }

            int maxId = -1;
            for (Integer id : super.elements.keySet()) {
                if (id > maxId) maxId = id;
            }
            super.id = maxId + 1;

        } catch (IOException e) {
            throw new ServiceException("Error loading from JSON file: " + fileName, e);
        }
    }

    private void saveToFile() {
        try {
            mapper.writeValue(new File(fileName), new ArrayList<>(super.getAll()));
        } catch (IOException e) {
            throw new ServiceException("Error saving to JSON file: " + fileName, e);
        }
    }

    @Override
    public T add(T entity) {
        T result = super.add(entity);
        saveToFile();
        return result;
    }

    @Override
    public boolean delete(int id) {
        boolean result = super.delete(id);
        if (result) saveToFile();
        return result;
    }

    @Override
    public void update(T entity) {
        super.update(entity);
        saveToFile();
    }
}