package com.example.learning.greeting;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/hello")
@Tag(name = "Greeting", description = "Simple greeting endpoints")
public class GreetingResource {

    private final GreetingService greetingService;

    public GreetingResource(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
            summary = "Greet someone",
            description = "Returns a configured greeting. When no name is provided, Quarkus is used."
    )
    public String hello(
            @Parameter(
                    description = "Name to include in the greeting",
                    required = false,
                    example = "SpringDeveloper",
                    schema = @Schema(type = SchemaType.STRING)
            )
            @QueryParam("name") String name) {
        return greetingService.greet(name);
    }
}
