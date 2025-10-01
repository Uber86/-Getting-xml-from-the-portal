package RequestApi.api.dto.response;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Objects;

@XmlRootElement(name = "GetRequestResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetRequestResponse {

    @XmlElement(name = "Request")
    private Request request;

    public GetRequestResponse() {
    }

    public GetRequestResponse(Request request) {
        this.request = request;
    }

    public Request getRequest() {
        return request;
    }

    public void setRequest(Request request) {
        this.request = request;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GetRequestResponse that = (GetRequestResponse) o;
        return Objects.equals(request, that.request);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(request);
    }

    @Override
    public String toString() {
        return "GetRequestResponse{" +
                "request=" + request +
                '}';
    }
}

