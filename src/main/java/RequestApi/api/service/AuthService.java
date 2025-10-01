package RequestApi.api.service;

import RequestApi.api.dto.Register;

public interface AuthService {

    boolean login(String userName, String password);

    boolean register(Register register);
}
