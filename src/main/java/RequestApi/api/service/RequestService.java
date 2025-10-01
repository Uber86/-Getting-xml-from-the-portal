package RequestApi.api.service;

import RequestApi.api.dto.response.GetRequestResponse;

import java.io.IOException;
import java.io.InputStream;

public interface RequestService {

    String extractTextFromRequest(GetRequestResponse dto);

    public GetRequestResponse yourXmlToDtoMethod(InputStream xmlStream) throws IOException;
}
