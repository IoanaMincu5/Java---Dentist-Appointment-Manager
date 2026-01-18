package repository;

import domain.IdentifiableEntity;
import exception.ServiceException;
import java.io.*;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public abstract class AbstractFileRepo<T extends IdentifiableEntity<Integer>> extends Repository<T> {
    private final String fileName;

    public AbstractFileRepo(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    protected abstract T entityFromString(String line);
    protected abstract String entityToString(T entity);


    private void loadFromFile() {
        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                T entity = entityFromString(line);
                super.elements.put(entity.getID(), entity);
            }
            int maxId = -1;
            for (Integer key : super.elements.keySet()) {
                if (key > maxId) {
                    maxId = key;
                }
            }
            super.id = maxId + 1;
        } catch (FileNotFoundException e) {
            System.out.println("Data file not found, a new one will be created: " + fileName);
        }
    }

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (T entity : super.getAll()) {
                writer.write(entityToString(entity)+"\n");
            }
        } catch (IOException e) {
            throw new ServiceException("Error saving to file: " + fileName, e);
        }
    }

    @Override
    public T add(T entity) {
        T result = super.add(entity);
        saveToFile();
        return entity;
    }

    @Override
    public boolean delete(int id) {
        boolean result = super.delete(id);
        if (result) {
            saveToFile();
        }
        return result;
    }

    @Override
    public void update(T entity) {
        super.update(entity);
        saveToFile();
    }
}