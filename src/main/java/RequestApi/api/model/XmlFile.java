package RequestApi.api.model;

import RequestApi.api.enums.Status;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * Класс XmlFile, сущность xml файлов привязанных к user
 */
@Entity
@Table(name = "xml_files")
public class XmlFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    private ZonedDateTime receivedAt;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.NEW;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public XmlFile() {
    }

    public XmlFile(Long id, String content, ZonedDateTime receivedAt, Status status, User user) {
        this.id = id;
        this.content = content;
        this.receivedAt = receivedAt;
        this.status = status;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public ZonedDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(ZonedDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        XmlFile xmlFile = (XmlFile) o;
        return Objects.equals(id, xmlFile.id) &&
                Objects.equals(content, xmlFile.content) &&
                Objects.equals(receivedAt, xmlFile.receivedAt) &&
                status == xmlFile.status && Objects.equals(user, xmlFile.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, content, receivedAt, status, user);
    }

    @Override
    public String toString() {
        return "XmlFile{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", receivedAt=" + receivedAt +
                ", status=" + status +
                ", user=" + user +
                '}';
    }
}
