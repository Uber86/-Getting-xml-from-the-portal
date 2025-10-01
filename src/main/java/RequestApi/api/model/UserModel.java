package RequestApi.api.model;

import RequestApi.api.enums.Role;
import RequestApi.api.model.response.GetRequestResponseModel;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "users")
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_surname")
    private String clientSurname;

    @Column(name = "client_name")
    private String clientName;

    @Column(name = "client_second_name")
    private String clientSecondName;

    private String email;

    private String username;

    private String phone;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GetRequestResponseModel> getRequestResponseModelList;

    public UserModel() {
    }

    public UserModel(Long id, String clientSurname, String clientName, String clientSecondName, String email, String username, String phone, String password, Role role, List<GetRequestResponseModel> getRequestResponseModelList) {
        this.id = id;
        this.clientSurname = clientSurname;
        this.clientName = clientName;
        this.clientSecondName = clientSecondName;
        this.email = email;
        this.username = username;
        this.phone = phone;
        this.password = password;
        this.role = role;
        this.getRequestResponseModelList = getRequestResponseModelList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<GetRequestResponseModel> getGetRequestResponseModelList() {
        return getRequestResponseModelList;
    }

    public void setGetRequestResponseModelList(List<GetRequestResponseModel> getRequestResponseModelList) {
        this.getRequestResponseModelList = getRequestResponseModelList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserModel userModel = (UserModel) o;
        return Objects.equals(id, userModel.id) && Objects.equals(clientSurname, userModel.clientSurname) && Objects.equals(clientName, userModel.clientName) && Objects.equals(clientSecondName, userModel.clientSecondName) && Objects.equals(email, userModel.email) && Objects.equals(username, userModel.username) && Objects.equals(phone, userModel.phone) && Objects.equals(password, userModel.password) && role == userModel.role && Objects.equals(getRequestResponseModelList, userModel.getRequestResponseModelList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientSurname, clientName, clientSecondName, email, username, phone, password, role, getRequestResponseModelList);
    }

    @Override
    public String toString() {
        return "UserModel{" +
                "id=" + id +
                ", clientSurname='" + clientSurname + '\'' +
                ", clientName='" + clientName + '\'' +
                ", clientSecondName='" + clientSecondName + '\'' +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", phone='" + phone + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                ", getRequestResponseModelList=" + getRequestResponseModelList +
                '}';
    }
}
