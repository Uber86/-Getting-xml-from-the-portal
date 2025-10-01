package RequestApi.api.model.response;

import RequestApi.api.model.UserModel;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "get_request_response")
public class GetRequestResponseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "getRequestResponse", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private RequestModel request;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserModel user;

    public GetRequestResponseModel() {
    }

    public GetRequestResponseModel(Long id, RequestModel request, UserModel user) {
        this.id = id;
        this.request = request;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RequestModel getRequest() {
        return request;
    }

    public void setRequest(RequestModel request) {
        this.request = request;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GetRequestResponseModel that = (GetRequestResponseModel) o;
        return Objects.equals(id, that.id) && Objects.equals(request, that.request) && Objects.equals(user, that.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, request, user);
    }

    @Override
    public String toString() {
        return "GetRequestResponseModel{" +
                "id=" + id +
                ", request=" + request +
                ", user=" + user +
                '}';
    }
}
