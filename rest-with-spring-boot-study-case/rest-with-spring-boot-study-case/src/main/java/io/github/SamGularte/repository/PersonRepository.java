package io.github.SamGularte.repository;

import io.github.SamGularte.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
