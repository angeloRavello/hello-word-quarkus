package pe.aravello;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<TaskDto> hello() {
        return List.of(new TaskDto(UUID.randomUUID(), "Se debe hacer cierta petición"));
    }
}
