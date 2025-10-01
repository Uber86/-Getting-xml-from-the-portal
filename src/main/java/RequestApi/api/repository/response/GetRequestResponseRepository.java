package RequestApi.api.repository.response;

import RequestApi.api.model.response.GetRequestResponseModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GetRequestResponseRepository extends JpaRepository<GetRequestResponseModel, Long> {
}
