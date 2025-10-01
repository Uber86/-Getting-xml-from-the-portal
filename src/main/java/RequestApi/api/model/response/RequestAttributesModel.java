package RequestApi.api.model.response;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "request_attributes")
public class RequestAttributesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "requestAttributes", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RequestAttributeModel> requestAttributeModelList;

    @OneToMany(mappedBy = "requestAttributes", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FileInfoModel> fileInfoModelList;

    @Column(name = "section_number")
    private String sectionNumber;

    @Column(name = "section_id")
    private String sectionId;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id")
    private RequestModel request;

    public RequestAttributesModel() {
    }

    public RequestAttributesModel(Long id, List<RequestAttributeModel> requestAttributeModelList,
                                  List<FileInfoModel> fileInfoModelList, String sectionNumber,
                                  String sectionId, RequestModel request) {
        this.id = id;
        this.requestAttributeModelList = requestAttributeModelList;
        this.fileInfoModelList = fileInfoModelList;
        this.sectionNumber = sectionNumber;
        this.sectionId = sectionId;
        this.request = request;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<RequestAttributeModel> getRequestAttributeModelList() {
        return requestAttributeModelList;
    }

    public void setRequestAttributeModelList(List<RequestAttributeModel> requestAttributeModelList) {
        this.requestAttributeModelList = requestAttributeModelList;
    }

    public List<FileInfoModel> getFileInfoModelList() {
        return fileInfoModelList;
    }

    public void setFileInfoModelList(List<FileInfoModel> fileInfoModelList) {
        this.fileInfoModelList = fileInfoModelList;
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

    public RequestModel getRequest() {
        return request;
    }

    public void setRequest(RequestModel request) {
        this.request = request;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestAttributesModel that = (RequestAttributesModel) o;
        return Objects.equals(id, that.id) && Objects.equals(requestAttributeModelList, that.requestAttributeModelList) && Objects.equals(fileInfoModelList, that.fileInfoModelList) && Objects.equals(sectionNumber, that.sectionNumber) && Objects.equals(sectionId, that.sectionId) && Objects.equals(request, that.request);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, requestAttributeModelList, fileInfoModelList, sectionNumber, sectionId, request);
    }

    @Override
    public String toString() {
        return "RequestAttributesModel{" +
                "id=" + id +
                ", requestAttributeModelList=" + requestAttributeModelList +
                ", fileInfoModelList=" + fileInfoModelList +
                ", sectionNumber='" + sectionNumber + '\'' +
                ", sectionId='" + sectionId + '\'' +
                ", request=" + request +
                '}';
    }
}
