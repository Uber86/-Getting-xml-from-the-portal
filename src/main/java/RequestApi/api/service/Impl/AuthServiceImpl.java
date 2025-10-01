package RequestApi.api.service.Impl;

import RequestApi.api.dto.Register;
import RequestApi.api.model.UserModel;
import RequestApi.api.repository.UserRepository;
import RequestApi.api.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static RequestApi.api.enums.Role.ADMIN;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repository;

    private final PasswordEncoder encoder;

    public AuthServiceImpl(UserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }


    @Override
    public boolean login(String userName, String password) {
        UserModel user = repository.findByUsername(userName);
        return user != null && encoder.matches(password, user.getPassword());
    }

    @Override
    public boolean register(Register register) {
        if (!checkEmail(register) || !checkRole(register)) {
            return false;
        }
        saveDateNewUser(register);
        return true;
    }

    private boolean checkEmail(Register register) {
        return !repository.existsByEmail(register.getEmail());
    }

    private boolean checkRole(Register register) {
        return register.getRole() != ADMIN;
    }

    private UserModel saveDateNewUser(Register register) {
        UserModel user = new UserModel();
        user.setUsername(register.getUsername());
        user.setClientSurname(register.getClientSurname());
        user.setClientName(register.getClientName());
        user.setClientSecondName(register.getClientSecondName());
        user.setEmail(register.getEmail());
        user.setPassword(encoder.encode(register.getPassword()));
        user.setPhone(register.getPhone());
        user.setRole(register.getRole());
        return repository.save(user);
    }
}
