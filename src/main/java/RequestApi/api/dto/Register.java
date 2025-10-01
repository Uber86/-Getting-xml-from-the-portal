package RequestApi.api.dto;

import RequestApi.api.enums.Role;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Objects;

public class Register {

    @Size(min = 4, max = 32, message = "Минимальное количество символов 4, максимальное количество символов 32")
    private String clientSurname;

    @Size(min = 4, max = 32, message = "Минимальное количество символов 4, максимальное количество символов 32")
    private String clientName;

    @Size(min = 2, max = 32, message = "Минимальное количество символов 4, максимальное количество символов 32")
    private String clientSecondName;

    @Size(min = 4, max = 32, message = "Минимальное количество символов 4, максимальное количество символов 32")
    private String email;

    @Size(min = 4, max = 32, message = "Минимальное количество символов 4, максимальное количество символов 32")
    private String username;


    @Size(min = 8, max = 16, message = "Минимальное количество символов 8, максимальное количество символов 16")
    private String password;

    /**
     * Номер телефона пользователя.
     * <p>
     * Должен соответствовать формату: +7 (XXX) XXX-XX-XX
     * </p>
     */
    @Pattern(regexp = "\\+7\\d{3}\\d{3}\\d{2}\\d{2}",
            message = "Неверный формат номера телефона")
    private String phone;

    private Role role;

    public Register() {
    }

    public Register(String clientSurname, String clientName, String clientSecondName, String email, String username, String password, String phone, Role role) {
        this.clientSurname = clientSurname;
        this.clientName = clientName;
        this.clientSecondName = clientSecondName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.role = role;
    }

    public String getClientSurname() {
        return clientSurname;
    }

    public void setClientSurname(String clientSurname) {
        this.clientSurname = clientSurname;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientSecondName() {
        return clientSecondName;
    }

    public void setClientSecondName(String clientSecondName) {
        this.clientSecondName = clientSecondName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Register register = (Register) o;
        return Objects.equals(clientSurname, register.clientSurname) && Objects.equals(clientName, register.clientName) && Objects.equals(clientSecondName, register.clientSecondName) && Objects.equals(email, register.email) && Objects.equals(username, register.username) && Objects.equals(password, register.password) && Objects.equals(phone, register.phone) && role == register.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientSurname, clientName, clientSecondName, email, username, password, phone, role);
    }

    @Override
    public String toString() {
        return "Register{" +
                "clientSurname='" + clientSurname + '\'' +
                ", clientName='" + clientName + '\'' +
                ", clientSecondName='" + clientSecondName + '\'' +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", role=" + role +
                '}';
    }
}
