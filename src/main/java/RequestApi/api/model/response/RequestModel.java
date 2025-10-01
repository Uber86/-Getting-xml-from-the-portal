package RequestApi.api.model.response;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "request")
public class RequestModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "request_id_portal")
    private String requestIdPortal;

    @Column(name = "branch_id_portal")
    private String branchIdPortal;

    @Column(name = "request_created_datetime")
    private String requestCreatedDateTime;

    @Column(name = "client_id_portal")
    private String clientIdPortal;

    @Column(name = "client_type_id")
    private String clientTypeId;

    @Column(name = "client_inn")
    private String clientINN;

    @Column(name = "client_phone")
    private String clientPhone;

    @Column(name = "client_email")
    private String clientEmail;

    @Column(name = "region_id")
    private String regionId;

    @Column(name = "branch_id")
    private String branchId;

    @Column(name = "request_type_id")
    private String requestTypeId;

    @Column(name = "request_version")
    private String requestVersion;

    @Column(name = "request_change_date")
    private String requestChangeDate;

    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RequestAttributesModel> requestAttributesModelList;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "get_request_response_id")
    private GetRequestResponseModel getRequestResponse;

    public RequestModel() {
    }

    public RequestModel(Long id, String requestId_Portal, String branchId_Portal, String request_CreatedDateTime, String clientId_Portal, String clientTypeId, String clientINN, String clientPhone, String clientEmail, String regionId, String branchId, String requestTypeId, String requestVersion, String requestChangeDate, List<RequestAttributesModel> requestAttributesModelList, GetRequestResponseModel getRequestResponse) {
        this.id = id;
        this.requestIdPortal = requestId_Portal;
        this.branchIdPortal = branchId_Portal;
        this.requestCreatedDateTime = request_CreatedDateTime;
        this.clientIdPortal = clientId_Portal;
        this.clientTypeId = clientTypeId;
        this.clientINN = clientINN;
        this.clientPhone = clientPhone;
        this.clientEmail = clientEmail;
        this.regionId = regionId;
        this.branchId = branchId;
        this.requestTypeId = requestTypeId;
        this.requestVersion = requestVersion;
        this.requestChangeDate = requestChangeDate;
        this.requestAttributesModelList = requestAttributesModelList;
        this.getRequestResponse = getRequestResponse;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestIdPortal() {
        return requestIdPortal;
    }

    public void setRequestIdPortal(String requestIdPortal) {
        this.requestIdPortal = requestIdPortal;
    }

    public String getBranchIdPortal() {
        return branchIdPortal;
    }

    public void setBranchIdPortal(String branchIdPortal) {
        this.branchIdPortal = branchIdPortal;
    }

    public String getRequestCreatedDateTime() {
        return requestCreatedDateTime;
    }

    public void setRequestCreatedDateTime(String requestCreatedDateTime) {
        this.requestCreatedDateTime = requestCreatedDateTime;
    }

    public String getClientIdPortal() {
        return clientIdPortal;
    }

    public void setClientIdPortal(String clientIdPortal) {
        this.clientIdPortal = clientIdPortal;
    }

    public String getClientTypeId() {
        return clientTypeId;
    }

    public void setClientTypeId(String clientTypeId) {
        this.clientTypeId = clientTypeId;
    }

    public String getClientINN() {
        return clientINN;
    }

    public void setClientINN(String clientINN) {
        this.clientINN = clientINN;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public String getRegionId() {
        return regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getRequestTypeId() {
        return requestTypeId;
    }

    public void setRequestTypeId(String requestTypeId) {
        this.requestTypeId = requestTypeId;
    }

    public String getRequestVersion() {
        return requestVersion;
    }

    public void setRequestVersion(String requestVersion) {
        this.requestVersion = requestVersion;
    }

    public String getRequestChangeDate() {
        return requestChangeDate;
    }

    public void setRequestChangeDate(String requestChangeDate) {
        this.requestChangeDate = requestChangeDate;
    }

    public List<RequestAttributesModel> getRequestAttributesModelList() {
        return requestAttributesModelList;
    }

    public void setRequestAttributesModelList(List<RequestAttributesModel> requestAttributesModelList) {
        this.requestAttributesModelList = requestAttributesModelList;
    }

    public GetRequestResponseModel getGetRequestResponse() {
        return getRequestResponse;
    }

    public void setGetRequestResponse(GetRequestResponseModel getRequestResponse) {
        this.getRequestResponse = getRequestResponse;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestModel that = (RequestModel) o;
        return Objects.equals(id, that.id) && Objects.equals(requestIdPortal, that.requestIdPortal) && Objects.equals(branchIdPortal, that.branchIdPortal) && Objects.equals(requestCreatedDateTime, that.requestCreatedDateTime) && Objects.equals(clientIdPortal, that.clientIdPortal) && Objects.equals(clientTypeId, that.clientTypeId) && Objects.equals(clientINN, that.clientINN) && Objects.equals(clientPhone, that.clientPhone) && Objects.equals(clientEmail, that.clientEmail) && Objects.equals(regionId, that.regionId) && Objects.equals(branchId, that.branchId) && Objects.equals(requestTypeId, that.requestTypeId) && Objects.equals(requestVersion, that.requestVersion) && Objects.equals(requestChangeDate, that.requestChangeDate) && Objects.equals(requestAttributesModelList, that.requestAttributesModelList) && Objects.equals(getRequestResponse, that.getRequestResponse);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, requestIdPortal, branchIdPortal, requestCreatedDateTime, clientIdPortal, clientTypeId, clientINN, clientPhone, clientEmail, regionId, branchId, requestTypeId, requestVersion, requestChangeDate, requestAttributesModelList, getRequestResponse);
    }

    @Override
    public String toString() {
        return "RequestModel{" +
                "id=" + id +
                ", requestIdPortal='" + requestIdPortal + '\'' +
                ", branchIdPortal='" + branchIdPortal + '\'' +
                ", request_CreatedDateTime='" + requestCreatedDateTime + '\'' +
                ", clientId_Portal='" + clientIdPortal + '\'' +
                ", clientTypeId='" + clientTypeId + '\'' +
                ", clientINN='" + clientINN + '\'' +
                ", clientPhone='" + clientPhone + '\'' +
                ", clientEmail='" + clientEmail + '\'' +
                ", regionId='" + regionId + '\'' +
                ", branchId='" + branchId + '\'' +
                ", requestTypeId='" + requestTypeId + '\'' +
                ", requestVersion='" + requestVersion + '\'' +
                ", requestChangeDate='" + requestChangeDate + '\'' +
                ", requestAttributesModelList=" + requestAttributesModelList +
                ", getRequestResponse=" + getRequestResponse +
                '}';
    }
}
