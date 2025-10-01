package RequestApi.api.dto.response;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class FileInfo {

    @XmlElement(name = "Content")
    private String content;

    @XmlElement(name = "ContentType")
    private String contentType;

    @XmlElement(name = "FileName")
    private String fileName;

    @XmlElement(name = "Name")
    private String name;

    public FileInfo() {
    }

    public FileInfo(String content, String contentType, String fileName, String name) {
        this.content = content;
        this.contentType = contentType;
        this.fileName = fileName;
        this.name = name;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FileInfo fileInfo = (FileInfo) o;
        return Objects.equals(content, fileInfo.content) && Objects.equals(contentType, fileInfo.contentType) && Objects.equals(fileName, fileInfo.fileName) && Objects.equals(name, fileInfo.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, contentType, fileName, name);
    }

    @Override
    public String toString() {
        return "FileInfo{" +
                "content='" + content + '\'' +
                ", contentType='" + contentType + '\'' +
                ", fileName='" + fileName + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
