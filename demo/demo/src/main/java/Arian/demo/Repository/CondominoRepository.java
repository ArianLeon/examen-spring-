package Arian.demo.Repository;

import Arian.demo.Entity.Condomino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CondominoRepository extends JpaRepository<Condomino, String> {
}
