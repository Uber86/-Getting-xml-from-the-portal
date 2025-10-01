package RequestApi.api.repository.response;

import RequestApi.api.model.response.RequestAttributesModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestAttributesRepository extends JpaRepository<RequestAttributesModel, Long> {
}
