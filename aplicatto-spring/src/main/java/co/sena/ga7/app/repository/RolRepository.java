package co.sena.ga7.app.repository;
import co.sena.ga7.app.domain.Rol; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface RolRepository extends JpaRepository<Rol,Long>{ Optional<Rol> findByNombre(String nombre); }
