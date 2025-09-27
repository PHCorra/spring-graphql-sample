package com.phcorra.graphql_sample.model;

public record UserInput(
         Integer age,
         String firstName,
         String lastName,
         Double debts,
         Double risk
) {
}
