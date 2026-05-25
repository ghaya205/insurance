package com.insurance.dao;

import java.io.*;
import java.util.*;

/**
 * Generic file-based storage using Java serialization.
 * Replaces the Spring Data JPA repositories.
 */
public class FileDao<T> {

    private final String filePath;

    public FileDao(String filePath) {
        this.filePath = filePath;
        File f = new File(filePath);
        if (!f.getParentFile().exists()) f.getParentFile().mkdirs();
    }

    @SuppressWarnings("unchecked")
    public List<T> loadAll() {
        File f = new File(filePath);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveAll(List<T> items) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(items);
        } catch (IOException e) {
            System.err.println("Error saving to " + filePath + ": " + e.getMessage());
        }
    }
}
