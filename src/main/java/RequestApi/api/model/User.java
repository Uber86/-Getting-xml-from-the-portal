package RequestApi.api.model;

import RequestApi.api.enums.Role;
import jakarta.persistence.*;

import java.util.List;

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
}
