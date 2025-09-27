package com.phcorra.graphql_sample.resolver;

import com.phcorra.graphql_sample.model.User;
import com.phcorra.graphql_sample.model.UserInput;
import com.phcorra.graphql_sample.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserResolver {

    private final UserRepository userRepository;

    public UserResolver(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @QueryMapping()
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @QueryMapping
    public User getUserById(@Argument String id) {
        return userRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public User createUser(@Argument UserInput userInput) {
        var user = new User();
        user.setAge(userInput.age());
        user.setFirstName(userInput.firstName());
        user.setLastName(userInput.lastName());
        user.setRisk(userInput.risk());
        user.setDebts(userInput.debts());

        return userRepository.save(user);
    }

}
