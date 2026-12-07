package br.com.ian.service.HTTP;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import br.com.ian.domain.HTTP.AgenciaHTTP;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/situacao-cadastral")
@RegisterRestClient(configKey = "situacao-cadastral-api")
interface SituacaoCadastralHTTPService {

    @GET 
    @Path ("{cnpj}")
    AgenciaHTTP buscarPorCnpj(String cnpj);

    
}