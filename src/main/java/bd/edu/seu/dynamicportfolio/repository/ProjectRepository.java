package bd.edu.seu.dynamicportfolio.repository;

import bd.edu.seu.dynamicportfolio.model.ProjectInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<ProjectInfo, String> {
}
