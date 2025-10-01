package RequestApi.api.model.response;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "file_info")
public class FileInfoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "content_type")
    private String contentType;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "name")
    private String name;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "request_attributes_id")
    private RequestAttributesModel requestAttributes;

    public FileInfoModel() {
    }

    public FileInfoModel(Long id, String content,
                         String contentType, String fileName,
                         String name, RequestAttributesModel requestAttributes) {
        this.id = id;
        this.content = content;
        this.contentType = contentType;
        this.fileName = fileName;
        this.name = name;
        this.requestAttributes = requestAttributes;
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

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RequestAttributesModel getRequestAttributes() {
        return requestAttributes;
    }

    public void setRequestAttributes(RequestAttributesModel requestAttributes) {
        this.requestAttributes = requestAttributes;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FileInfoModel that = (FileInfoModel) o;
        return Objects.equals(id, that.id) && Objects.equals(content, that.content) && Objects.equals(contentType, that.contentType) && Objects.equals(fileName, that.fileName) && Objects.equals(name, that.name) && Objects.equals(requestAttributes, that.requestAttributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, content, contentType, fileName, name, requestAttributes);
    }

    @Override
    public String toString() {
        return "FileInfoModel{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", contentType='" + contentType + '\'' +
                ", fileName='" + fileName + '\'' +
                ", name='" + name + '\'' +
                ", requestAttributes=" + requestAttributes +
                '}';
    }
}
