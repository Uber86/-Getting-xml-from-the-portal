package RequestApi.api.dto.response;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import java.util.List;
import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class RequestAttributes {

    @XmlElementWrapper(name = "Attributes")
    @XmlElement(name = "RequestAttribute")
    private List<RequestAttribute> requestAttributeList;

    @XmlElementWrapper(name = "AttachedFiles")
    @XmlElement(name = "FileInfo")
    private List<FileInfo> fileInfoList;

    @XmlElement(name = "SectionNumber")
    private String sectionNumber;

    @XmlElement(name = "SectionId")
    private String sectionId;

    public RequestAttributes() {
    }

    public RequestAttributes(List<RequestAttribute> requestAttributeList, List<FileInfo> fileInfoList, String sectionNumber, String sectionId) {
        this.requestAttributeList = requestAttributeList;
        this.fileInfoList = fileInfoList;
        this.sectionNumber = sectionNumber;
        this.sectionId = sectionId;
    }

    public List<RequestAttribute> getRequestAttributeList() {
        return requestAttributeList;
    }

    public void setRequestAttributeList(List<RequestAttribute> requestAttributeList) {
        this.requestAttributeList = requestAttributeList;
    }

    public List<FileInfo> getFileInfoList() {
        return fileInfoList;
    }

    public void setFileInfoList(List<FileInfo> fileInfoList) {
        this.fileInfoList = fileInfoList;
    }

    public String getSectionNumber() {
        return sectionNumber;
    }

    public void setSectionNumber(String sectionNumber) {
        this.sectionNumber = sectionNumber;
    }

    public String getSectionId() {
        return sectionId;
    }

    public void setSectionId(String sectionId) {
        this.sectionId = sectionId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestAttributes that = (RequestAttributes) o;
        return Objects.equals(requestAttributeList, that.requestAttributeList) && Objects.equals(fileInfoList, that.fileInfoList) && Objects.equals(sectionNumber, that.sectionNumber) && Objects.equals(sectionId, that.sectionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestAttributeList, fileInfoList, sectionNumber, sectionId);
    }

    @Override
    public String toString() {
        return "RequestAttributes{" +
                "requestAttributeList=" + requestAttributeList +
                ", fileInfoList=" + fileInfoList +
                ", sectionNumber='" + sectionNumber + '\'' +
                ", sectionId='" + sectionId + '\'' +
                '}';
    }
}
