package repository;

import domain.IdentifiableEntity;
import exception.ServiceException;
import java.io.*;
import java.util.Map;

public class BinaryRepo<T extends IdentifiableEntity<Integer>> extends Repository<T> {
    private final String fileName;

    public BinaryRepo(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            super.elements = (Map<Integer, T>) ois.readObject();
            int maxId = -1;
            for (Integer key : super.elements.keySet()) {
                if (key > maxId) {
                    maxId = key;
                }
            }
            super.id = maxId + 1;
        } catch (FileNotFoundException e) {
            System.out.println("Binary data file not found, a new one will be created: " + fileName);
        } catch (IOException | ClassNotFoundException e) {
            throw new ServiceException("Error loading from binary file: " + fileName, e);
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(super.elements);
        } catch (IOException e) {
            throw new ServiceException("Error saving to binary file: " + fileName, e);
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