package RequestApi.api.service.Impl;

import RequestApi.api.dto.response.*;
import RequestApi.api.exception.UserNotFoundException;
import RequestApi.api.repository.response.GetRequestResponseRepository;
import RequestApi.api.service.UserSecurityContextHolder;
import RequestApi.api.service.RequestService;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

@Service
public class RequestServiceImpl implements RequestService {

    private final GetRequestResponseRepository getRequestResponseRepository;
    private final UserSecurityContextHolder userSecurityContextHolder;

    public RequestServiceImpl(GetRequestResponseRepository getRequestResponseRepository, UserSecurityContextHolder userSecurityContextHolder) {
        this.getRequestResponseRepository = getRequestResponseRepository;
        this.userSecurityContextHolder = userSecurityContextHolder;
    }

    @Override
    public String extractTextFromRequest(GetRequestResponse dto) {
        if (dto.getRequest().getClientPhone().equals(userSecurityContextHolder.getCurrentUserPhone())){
            StringBuilder sb = new StringBuilder();
            Request req = dto.getRequest();
            sb.append(extractTextFromRequestDto(req));
            
            return sb.toString();
        }
        throw new UserNotFoundException();

    }

    private String extractTextFromRequestDto(Request req) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.join(" ", Arrays.asList(
                req.getRequestIdPortal(), req.getBranchIdPortal(), req.getRequestCreatedDateTime(),
                req.getClientIdPortal(), req.getClientTypeId(), req.getClientINN(), req.getClientPhone(),
                req.getClientEmail(), req.getRegionId(), req.getBranchId(), req.getRequestTypeId(),
                req.getRequestVersion(), req.getRequestChangeDate()
        )));
        sb.append(" ");

        for (RequestAttributes attr : req.getRequestAttributesList()) {
            sb.append(extractTextFromRequestAttributesDto(attr));
            sb.append(" ");
        }
        return sb.toString();
    }

    private String extractTextFromRequestAttributesDto(RequestAttributes attr) {
        StringBuilder sb = new StringBuilder();

        sb.append(attr.getSectionId()).append(" ").append(attr.getSectionNumber()).append(" ");

        for (RequestAttribute a : attr.getRequestAttributeList()) {
            sb.append(a.getName()).append(": ").append(a.getValue()).append(" ");
        }
        for (FileInfo file : attr.getFileInfoList()) {
            sb.append(file.getName()).append(", ");
        }
        return sb.toString();
    }

    @Override
    public GetRequestResponse yourXmlToDtoMethod(InputStream xmlStream) throws IOException {
        XmlMapper xmlMapper = new XmlMapper();
        return xmlMapper.readValue(xmlStream, GetRequestResponse.class);
    }
}
