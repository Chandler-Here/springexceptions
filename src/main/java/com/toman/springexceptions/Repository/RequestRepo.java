package com.toman.springexceptions.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.toman.springexceptions.model.RestModel;

@Repository
public interface RequestRepo extends JpaRepository<RestModel, Long> {
    
}
