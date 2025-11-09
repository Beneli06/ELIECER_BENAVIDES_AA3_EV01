package co.sena.ga7.app.repository;
import co.sena.ga7.app.domain.Curso; import co.sena.ga7.app.domain.Usuario; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CursoRepository extends JpaRepository<Curso,Long>{ List<Curso> findByDocente(Usuario docente); }
