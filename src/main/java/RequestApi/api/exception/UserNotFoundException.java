package RequestApi.api.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(Long userId) {
        super("Пользователь с ID " + userId + " не найден");
    }

    public UserNotFoundException(String username) {
        super("Пользователь " + username + " не найден");
    }


    public UserNotFoundException() {
        super("Пользователь не найден");
    }
}
