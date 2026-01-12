package br.com.dio.dao;

import br.com.dio.exception.EmptyStorageException;
import br.com.dio.exception.UserNotFoundException;
import br.com.dio.model.UserModel;

import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private long nextId = 1L;

    private final List<UserModel> models = new ArrayList<>();

    public UserModel save(final UserModel userModel) {
        userModel.setId(nextId++);
        models.add(userModel);
        return userModel;
    }

    public UserModel update(final UserModel userModel) {
        var toUpdate = findById(userModel.getId());
        models.remove(toUpdate);
        models.add(userModel);
        return userModel;
    }

    public UserModel findById(final Long id) {
        verifyStorage();
        var message = String.format("Não existe usuário com o id %s cadstrado", id);
        return models.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(message));
    }

    public void delete(final Long id) {
        var toDelete = findById(id);
        models.remove(toDelete);
    }

    public List<UserModel> findAll() {
        List<UserModel> result;
        try {
            verifyStorage();
            result = models;
        } catch (EmptyStorageException err) {
            err.printStackTrace();
            result = new ArrayList<>();
        }
        return result;
    }

    private void verifyStorage() {
        if (models.isEmpty()) throw new EmptyStorageException("O armazenamento está vazio");
    }
}
