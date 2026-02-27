package com.amila.learn.wflxgql.repository;

import com.amila.learn.wflxgql.model.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface UserRepository extends ReactiveCrudRepository<User, Long> {
    Flux<User> findByDepartmentId(Long departmentId);
}
