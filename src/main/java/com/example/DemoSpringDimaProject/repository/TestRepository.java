package com.example.DemoSpringDimaProject.repository;

import com.example.DemoSpringDimaProject.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepository extends JpaRepository<UserModel, Long> {
}
