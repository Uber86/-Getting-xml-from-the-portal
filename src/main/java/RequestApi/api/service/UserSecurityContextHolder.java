package RequestApi.api.service;

import RequestApi.api.exception.UserNotFoundException;
import RequestApi.api.model.UserModel;
import RequestApi.api.repository.UserRepository;
import RequestApi.api.security.UsersDetailsService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserSecurityContextHolder {

    private UsersDetailsService usersDetailsService;

    private UserRepository repository;

    public UserSecurityContextHolder(UsersDetailsService usersDetailsService, UserRepository repository) {
        this.usersDetailsService = usersDetailsService;
        this.repository = repository;
    }

    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            UserDetails userDetails = usersDetailsService.loadUserByUsername(username);
            UserModel user = repository.findByUsername(userDetails.getUsername());
            if (user == null){
                throw new UserNotFoundException("User not found");
            }
            return user.getId();
        }
        throw new UserNotFoundException("No authenticated user found");
    }

    public String getCurrentUserPhone() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            UserDetails userDetails = usersDetailsService.loadUserByUsername(username);
            UserModel user = repository.findByUsername(userDetails.getUsername());
            if (user == null) {
                throw new UserNotFoundException("User not found");
            }
            return user.getPhone();
        }
        throw new UserNotFoundException("No authenticated user found");
    }

}
