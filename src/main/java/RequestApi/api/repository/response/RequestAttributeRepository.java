package RequestApi.api.repository.response;

import RequestApi.api.model.response.RequestAttributeModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestAttributeRepository extends JpaRepository<RequestAttributeModel, Long> {
}
