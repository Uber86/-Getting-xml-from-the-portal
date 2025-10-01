package RequestApi.api.repository.response;

import RequestApi.api.model.response.RequestModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestRepository extends JpaRepository<RequestModel, Long> {
}
