package com.viplav.todo;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

@Path("/api/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TodoResource {

    @GET
    public List<Todo> list() {
        return Todo.listAll();
    }

    @GET
    @Path("/{id}")
    public Todo get(@PathParam("id") Long id) {
        return Todo.<Todo>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Todo " + id + " not found"));
    }

    @POST
    @Transactional
    public Response create(TodoRequest request) {
        if (request == null || request.title == null || request.title.isBlank()) {
            throw new BadRequestException("title is required");
        }
        Todo todo = new Todo();
        todo.title = request.title;
        todo.description = request.description;
        todo.completed = request.completed != null && request.completed;
        todo.persist();
        return Response.created(URI.create("/api/todos/" + todo.id)).entity(todo).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Todo update(@PathParam("id") Long id, TodoRequest request) {
        Todo todo = Todo.findById(id);
        if (todo == null) {
            throw new NotFoundException("Todo " + id + " not found");
        }
        if (request.title != null) {
            todo.title = request.title;
        }
        if (request.description != null) {
            todo.description = request.description;
        }
        if (request.completed != null) {
            todo.completed = request.completed;
        }
        return todo;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        boolean deleted = Todo.deleteById(id);
        if (!deleted) {
            throw new NotFoundException("Todo " + id + " not found");
        }
    }
}
