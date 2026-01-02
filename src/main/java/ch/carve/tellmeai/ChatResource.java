package ch.carve.tellmeai;

import io.smallrye.mutiny.Multi;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/tellme")
public class ChatResource {

    @Inject
    private AskAiService askAiService;

    @Path("/{topic}")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Multi<String> read(@PathParam("topic") String topic) {
        return askAiService.tellme(topic);
    }
}