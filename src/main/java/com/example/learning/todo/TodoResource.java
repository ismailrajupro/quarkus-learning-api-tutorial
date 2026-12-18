package com.example.learning.todo;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.net.URI;
import java.util.List;

/**
 * Spring Boot equivalent: @RestController + @RequestMapping("/api/todos").
 */
@Path("/api/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Todos", description = "CRUD operations for todos")
public class TodoResource {

    @Inject
    TodoService todoService;

    @GET
    @Operation(summary = "List todos", description = "Returns all todos")
    @APIResponse(responseCode = "200", description = "Todos returned")
    public List<TodoResponse> list() {
        return todoService.listAll();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get a todo", description = "Returns one todo by id")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Todo found"),
            @APIResponse(responseCode = "404", description = "Todo not found")
    })
    public TodoResponse get(
            @Parameter(description = "Todo id", required = true, example = "1")
            @PathParam("id") Long id) {
        return todoService.findById(id);
    }

    @POST
    @Operation(summary = "Create a todo", description = "Creates a new todo and returns its representation")
    @APIResponses({
            @APIResponse(responseCode = "201", description = "Todo created"),
            @APIResponse(responseCode = "400", description = "Invalid request body")
    })
    public Response create(@Valid TodoRequest request) {
        TodoResponse created = todoService.create(request);
        return Response.created(URI.create("/api/todos/" + created.id()))
                .entity(created)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update a todo", description = "Updates the title and completion status of a todo")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Todo updated"),
            @APIResponse(responseCode = "400", description = "Invalid request body"),
            @APIResponse(responseCode = "404", description = "Todo not found")
    })
    public TodoResponse update(
            @Parameter(description = "Todo id", required = true, example = "1")
            @PathParam("id") Long id,
            @Valid TodoRequest request) {
        return todoService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete a todo", description = "Deletes a todo by id")
    @APIResponses({
            @APIResponse(responseCode = "204", description = "Todo deleted"),
            @APIResponse(responseCode = "404", description = "Todo not found")
    })
    public Response delete(
            @Parameter(description = "Todo id", required = true, example = "1")
            @PathParam("id") Long id) {
        todoService.delete(id);
        return Response.noContent().build();
    }
}
