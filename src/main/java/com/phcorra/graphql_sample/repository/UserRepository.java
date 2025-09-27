package com.phcorra.graphql_sample.repository;

import com.phcorra.graphql_sample.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}
