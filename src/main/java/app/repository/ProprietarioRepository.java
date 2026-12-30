package app.repository;

import app.entity.ProprietarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProprietarioRepository extends JpaRepository<ProprietarioEntity, Long> {
}
