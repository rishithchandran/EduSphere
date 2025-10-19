package com.keralacollegefinder.api.repository;

import com.keralacollegefinder.api.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
}