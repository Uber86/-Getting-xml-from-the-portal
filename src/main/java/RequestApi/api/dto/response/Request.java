package RequestApi.api.dto.response;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import java.util.List;
import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class Request {

    @XmlElement(name="RequestId_Portal")
    private String requestIdPortal;

    @XmlElement(name="BranchId_Portal")
    private String branchIdPortal;

    @XmlElement(name="Request_CreatedDateTime")
    private String requestCreatedDateTime;

    @XmlElement(name="ClientId_Portal")
    private String clientIdPortal;

    @XmlElement(name="ClientTypeId")
    private String clientTypeId;

    @XmlElement(name="ClientINN")
    private String clientINN;

    @XmlElement(name="ClientPhone")
    private String clientPhone;

    @XmlElement(name="ClientEmail")
    private String clientEmail;

    @XmlElement(name="RegionId")
    private String regionId;

    @XmlElement(name="BranchId")
    private String branchId;

    @XmlElement(name="RequestTypeId")
    private String requestTypeId;

    @XmlElement(name="RequestVersion")
    private String requestVersion;

    @XmlElement(name="RequestChangeDate")
    private String requestChangeDate;

    @XmlElementWrapper(name="Attributes")
    @XmlElement(name="RequestAttributes")
    private List<RequestAttributes> requestAttributesList;

    public Request() {
    }

    public Request(String requestIdPortal, String branchIdPortal,
                   String requestCreatedDateTime, String clientIdPortal,
                   String clientTypeId, String clientINN, String clientPhone,
                   String clientEmail, String regionId, String branchId, String requestTypeId,
                   String requestVersion, String requestChangeDate,
                   List<RequestAttributes> requestAttributesList) {
        this.requestIdPortal = requestIdPortal;
        this.branchIdPortal = branchIdPortal;
        this.requestCreatedDateTime = requestCreatedDateTime;
        this.clientIdPortal = clientIdPortal;
        this.clientTypeId = clientTypeId;
        this.clientINN = clientINN;
        this.clientPhone = clientPhone;
        this.clientEmail = clientEmail;
        this.regionId = regionId;
        this.branchId = branchId;
        this.requestTypeId = requestTypeId;
        this.requestVersion = requestVersion;
        this.requestChangeDate = requestChangeDate;
        this.requestAttributesList = requestAttributesList;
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

    public List<RequestAttributes> getRequestAttributesList() {
        return requestAttributesList;
    }

    public void setRequestAttributesList(List<RequestAttributes> requestAttributesList) {
        this.requestAttributesList = requestAttributesList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Request request = (Request) o;
        return Objects.equals(requestIdPortal, request.requestIdPortal) && Objects.equals(branchIdPortal, request.branchIdPortal) && Objects.equals(requestCreatedDateTime, request.requestCreatedDateTime) && Objects.equals(clientIdPortal, request.clientIdPortal) && Objects.equals(clientTypeId, request.clientTypeId) && Objects.equals(clientINN, request.clientINN) && Objects.equals(clientPhone, request.clientPhone) && Objects.equals(clientEmail, request.clientEmail) && Objects.equals(regionId, request.regionId) && Objects.equals(branchId, request.branchId) && Objects.equals(requestTypeId, request.requestTypeId) && Objects.equals(requestVersion, request.requestVersion) && Objects.equals(requestChangeDate, request.requestChangeDate) && Objects.equals(requestAttributesList, request.requestAttributesList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestIdPortal, branchIdPortal, requestCreatedDateTime, clientIdPortal, clientTypeId, clientINN, clientPhone, clientEmail, regionId, branchId, requestTypeId, requestVersion, requestChangeDate, requestAttributesList);
    }

    @Override
    public String toString() {
        return "Request{" +
                "requestIdPortal='" + requestIdPortal + '\'' +
                ", branchIdPortal='" + branchIdPortal + '\'' +
                ", requestCreatedDateTime='" + requestCreatedDateTime + '\'' +
                ", clientIdPortal='" + clientIdPortal + '\'' +
                ", clientTypeId='" + clientTypeId + '\'' +
                ", clientINN='" + clientINN + '\'' +
                ", clientPhone='" + clientPhone + '\'' +
                ", clientEmail='" + clientEmail + '\'' +
                ", regionId='" + regionId + '\'' +
                ", branchId='" + branchId + '\'' +
                ", requestTypeId='" + requestTypeId + '\'' +
                ", requestVersion='" + requestVersion + '\'' +
                ", requestChangeDate='" + requestChangeDate + '\'' +
                ", requestAttributesList=" + requestAttributesList +
                '}';
    }
}
