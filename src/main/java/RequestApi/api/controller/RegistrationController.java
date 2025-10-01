package RequestApi.api.controller;

import RequestApi.api.dto.Register;
import RequestApi.api.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class RegistrationController {

    private final AuthService authService;

    public RegistrationController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Register register(@RequestBody Register register) {
        if (authService.register(register)) {
            return register;
        } else {
            throw new
                    ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }


}
