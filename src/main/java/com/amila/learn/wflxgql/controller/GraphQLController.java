package com.amila.learn.wflxgql.controller;

import com.amila.learn.wflxgql.model.Department;
import com.amila.learn.wflxgql.model.User;
import com.amila.learn.wflxgql.repository.DepartmentRepository;
import com.amila.learn.wflxgql.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@Controller
@RequiredArgsConstructor
public class GraphQLController {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    // Query Resolvers
    @QueryMapping
    public Flux<User> allUsers() {
        return userRepository.findAll();
    }

    @QueryMapping
    public Mono<User> userById(@Argument Long id) {
        return userRepository.findById(id);
    }

    @QueryMapping
    public Flux<Department> allDepartments() {
        return departmentRepository.findAll();
    }

    @QueryMapping
    public Mono<Department> departmentById(@Argument Long id) {
        return departmentRepository.findById(id);
    }

    // Field Resolvers
    @SchemaMapping(typeName = "User", field = "department")
    public Mono<Department> getDepartment(User user) {
        if (user.getDepartmentId() == null) {
            return Mono.empty();
        }
        return departmentRepository.findById(user.getDepartmentId());
    }

    @SchemaMapping(typeName = "Department", field = "users")
    public Flux<User> getUsers(Department department) {
        return userRepository.findByDepartmentId(department.getId());
    }

    // Mutation Resolvers
    @MutationMapping
    public Mono<User> createUser(@Argument Map<String, Object> input) {
        User user = new User();
        user.setName((String) input.get("name"));
        user.setEmail((String) input.get("email"));
        if (input.get("departmentId") != null) {
            user.setDepartmentId(Long.valueOf(input.get("departmentId").toString()));
        }
        return userRepository.save(user);
    }

    @MutationMapping
    public Mono<User> updateUser(@Argument Long id, @Argument Map<String, Object> input) {
        return userRepository.findById(id).flatMap(user -> {
            user.setName((String) input.get("name"));
            user.setEmail((String) input.get("email"));
            if (input.get("departmentId") != null) {
                user.setDepartmentId(Long.valueOf(input.get("departmentId").toString()));
            }
            return userRepository.save(user);
        });
    }

    @MutationMapping
    public Mono<Boolean> deleteUser(@Argument Long id) {
        return userRepository.deleteById(id).thenReturn(true).onErrorReturn(false);
    }

    @MutationMapping
    public Mono<Department> createDepartment(@Argument Map<String, Object> input) {
        Department department = new Department();
        department.setName((String) input.get("name"));
        department.setLocation((String) input.get("location"));
        return departmentRepository.save(department);
    }

    @MutationMapping
    public Mono<Department> updateDepartment(@Argument Long id, @Argument Map<String, Object> input) {
        return departmentRepository.findById(id).flatMap(department -> {
            department.setName((String) input.get("name"));
            department.setLocation((String) input.get("location"));
            return departmentRepository.save(department);
        });
    }

    @MutationMapping
    public Mono<Boolean> deleteDepartment(@Argument Long id) {
        return departmentRepository.deleteById(id).thenReturn(true).onErrorReturn(false);
    }
}
