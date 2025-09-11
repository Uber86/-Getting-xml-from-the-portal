package RequestApi.api.model;

import RequestApi.api.enums.Role;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

/**
 * Класс User, сущность пользователя
 */
@Entity
@Table(name= "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientSurname;

    private String clientName;

    private String clientSecondName;

    private String email;

    private String phone;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<XmlFile> xmlFileList;

    public User() {
    }

    public User(Long id, String clientSurname, String clientName,
                String clientSecondName, String email, String phone,
                String password, Role role, List<XmlFile> xmlFileList) {
        this.id = id;
        this.clientSurname = clientSurname;
        this.clientName = clientName;
        this.clientSecondName = clientSecondName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.role = role;
        this.xmlFileList = xmlFileList;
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

    public List<XmlFile> getXmlFileList() {
        return xmlFileList;
    }

    public void setXmlFileList(List<XmlFile> xmlFileList) {
        this.xmlFileList = xmlFileList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id) && Objects.equals(clientSurname, user.clientSurname) && Objects.equals(clientName, user.clientName) && Objects.equals(clientSecondName, user.clientSecondName) && Objects.equals(email, user.email) && Objects.equals(phone, user.phone) && Objects.equals(password, user.password) && role == user.role && Objects.equals(xmlFileList, user.xmlFileList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientSurname, clientName, clientSecondName, email, phone, password, role, xmlFileList);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", clientSurname='" + clientSurname + '\'' +
                ", clientName='" + clientName + '\'' +
                ", clientSecondName='" + clientSecondName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                ", xmlFileList=" + xmlFileList +
                '}';
    }
}
