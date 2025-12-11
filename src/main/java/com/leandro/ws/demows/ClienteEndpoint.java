package com.leandro.ws.demows;




import com.leandro.customer.ClienteResponse;
import com.leandro.customer.GetClientesRequest;
import com.leandro.customer.GetClientesResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class ClienteEndpoint {

    @PayloadRoot(namespace = "https://leandro.com/customer", localPart = "getClientesRequest")
    @ResponsePayload
    public GetClientesResponse getClientes(@RequestPayload GetClientesRequest request) {

        GetClientesResponse response = new GetClientesResponse();
        ClienteResponse cr = new ClienteResponse();
        cr.setStatus("success");
        response.setClientes(cr);

        return response;
    }
}
