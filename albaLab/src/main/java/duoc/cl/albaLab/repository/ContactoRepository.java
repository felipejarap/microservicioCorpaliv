package duoc.cl.albaLab.repository;

import duoc.cl.albaLab.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}