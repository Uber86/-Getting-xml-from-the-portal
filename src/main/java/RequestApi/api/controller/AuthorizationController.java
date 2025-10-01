package RequestApi.api.controller;

import RequestApi.api.dto.Login;
import RequestApi.api.service.AuthService;
import RequestApi.api.service.Impl.AuthServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AuthorizationController {

    private final AuthService authService;

    public AuthorizationController(AuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/login")
    public Login login(@RequestBody Login login) {
        if (authService.login(login.getUsername(), login.getPassword())) {
            return login;
        } else {
            throw new
                    ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
    }
}
