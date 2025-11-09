package co.sena.ga7.app.repository;
import co.sena.ga7.app.domain.Usuario; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UsuarioRepository extends JpaRepository<Usuario,Long>{ Optional<Usuario> findByEmail(String email); }
