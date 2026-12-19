package com.example.health_monitor.bio_data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BioDataRepository extends JpaRepository<BioDataEntity, Long> {

}
