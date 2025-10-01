package RequestApi.api.model.response;

import jakarta.persistence.*;
import org.apache.kafka.common.record.UnalignedMemoryRecords;

import java.util.Objects;

@Entity
@Table(name = "request_attribute")
public class RequestAttributeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "value")
    private String value;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "request_attributes_id")
    private RequestAttributesModel requestAttributes;

    public RequestAttributeModel() {
    }

    public RequestAttributeModel(Long id, String name, String value, RequestAttributesModel requestAttributes) {
        this.id = id;
        this.name = name;
        this.value = value;
        this.requestAttributes = requestAttributes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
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
        RequestAttributeModel that = (RequestAttributeModel) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(value, that.value) && Objects.equals(requestAttributes, that.requestAttributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, value, requestAttributes);
    }

    @Override
    public String toString() {
        return "RequestAttributeModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", requestAttributes=" + requestAttributes +
                '}';
    }
}
