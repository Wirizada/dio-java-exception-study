import br.com.dio.dao.UserDAO;
import br.com.dio.exception.EmptyStorageException;
import br.com.dio.exception.UserNotFoundException;
import br.com.dio.exception.ValidatorException;
import br.com.dio.model.MenuOption;
import br.com.dio.model.UserModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import static br.com.dio.validator.UserValidator.verifyModel;


public class Main {

    private final static UserDAO dao = new UserDAO();

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            var scanner = new Scanner(System.in);
            System.out.println("Bem vindo ao cadastro de usuários, selecione a opção desejada:");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Atualizar");
            System.out.println("3 - Deletar");
            System.out.println("4 - Buscar por identificador");
            System.out.println("5 - Listar");
            System.out.println("6 - Sair");

            var option = scanner.nextInt();

            var selectedOption = MenuOption.values()[option - 1];
            switch (selectedOption) {
                case SAVE -> {
                    try {
                        var user = dao.save(requestToSave());
                            System.out.printf("Usuário cadastrado %s", user);
                    }   catch ( ValidatorException err) {
                            System.out.println(err.getMessage());
                            err.printStackTrace();
                    }   finally {
                            System.out.println("==============================");
                    }
                }
                case UPDATE ->  {
                    try {
                        var user = dao.update(requestToUpdate());
                            System.out.printf("Usuário atualizado %s", user);
                    }   catch (UserNotFoundException | EmptyStorageException err) {
                        System.out.println(err.getMessage());
                    }   catch (ValidatorException err) {
                        System.out.println(err.getMessage());
                        err.printStackTrace();
                    }   finally {
                            System.out.println("==============================");
                    }
                }
                case DELETE -> {
                    try {
                            dao.delete(requestId());
                            System.out.println("Usuário deletado com sucesso");
                    }   catch (UserNotFoundException | EmptyStorageException err){
                            System.out.println(err.getMessage());
                    }   finally {
                            System.out.println("==============================");
                    }
                }
                case FIND_BY_ID -> {
                    try{
                            var id = requestId();
                            var user = dao.findById(id);
                            System.out.printf("Usuártios com id %s:", id);
                            System.out.println(user);
                    }   catch (UserNotFoundException | EmptyStorageException err){
                            System.out.println(err.getMessage());
                    }   finally {
                            System.out.println("==============================");
                    }
                }
                case FIND_ALL -> {
                    var users = dao.findAll();
                    System.out.println("Lista de usuários:");
                    System.out.println("------------------");
                    users.forEach(System.out::println);
                    System.out.println("------------------");
                }
                case EXIT -> System.exit(0);
            }
        }
    }

    private static long requestId() {
        System.out.println("Digite o identificador do usuário:");
        return scanner.nextLong();
    }

    private static UserModel requestToSave() throws ValidatorException {
        System.out.println("Digite o nome do usuário:");
        var name = scanner.next();
        System.out.println("Digite o e-mail do usuário:");
        var email = scanner.next();
        System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy):");
        var birthdayString = scanner.next();
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = LocalDate.parse(birthdayString, formatter);
        return validateInputs(0L, name, email, birthday);
    }

    private static UserModel requestToUpdate() throws ValidatorException {
        System.out.println("Digite o identificador do usuário:");
        var id = scanner.nextLong();
        System.out.println("Digite o nome do usuário:");
        var name = scanner.next();
        System.out.println("Digite o e-mail do usuário:");
        var email = scanner.next();
        System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy):");
        var birthdayString = scanner.next();
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = LocalDate.parse(birthdayString, formatter);
        return validateInputs(0L, name, email, birthday);
    }


    private static UserModel validateInputs(final long id,
                                     final String name,
                                     final String email,
                                     LocalDate birthday) throws ValidatorException {
        var user = new UserModel(0L, name, email, birthday);
        verifyModel(user);
        return user;
    }
}