package com.trabajo.Taller1.repository;

import com.trabajo.Taller1.model.Referee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefereeRepository extends JpaRepository<Referee, Integer>{   
}
