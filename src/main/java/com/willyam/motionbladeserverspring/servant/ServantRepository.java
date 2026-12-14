package com.willyam.motionbladeserverspring.servant;

import com.willyam.motionbladeserverspring.servant.domain.Servant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ServantRepository extends JpaRepository<Servant, UUID> {
    Optional<Servant> findByName(String name);
}
