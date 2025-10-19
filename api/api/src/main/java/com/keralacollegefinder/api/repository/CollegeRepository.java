package com.keralacollegefinder.api.repository;

import com.keralacollegefinder.api.model.College;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CollegeRepository extends JpaRepository<College, Integer> {

    List<College> findByDistrict(String district);
}