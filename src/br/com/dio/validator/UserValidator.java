package br.com.dio.validator;

import br.com.dio.exception.ValidatorException;
import br.com.dio.model.UserModel;

public class UserValidator {

    private UserValidator() {

    }

    public static void verifyModel(final UserModel user) throws ValidatorException {
        if (stringIsBlank(user.getName())) {
            throw new ValidatorException("Informe um nome válido");
        }
        if(user.getName().length() < 3) {
            throw new ValidatorException("O nome deve conter ao menos 3 caracteres");
        }
        if ((!user.getEmail().contains("@")) || (!user.getEmail().contains(".com"))) {
            throw new ValidatorException("Informe um e-mail válido");
        }
        if (stringIsBlank(user.getEmail())) {
            throw new ValidatorException("Informe um e-mail válido");
        }
    }

    private static boolean stringIsBlank(final String str) {
        return str == null || str.trim().isBlank();
    }

}
