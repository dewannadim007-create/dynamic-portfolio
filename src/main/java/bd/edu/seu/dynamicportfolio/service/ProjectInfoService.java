package bd.edu.seu.dynamicportfolio.service;

import bd.edu.seu.dynamicportfolio.model.ProjectInfo;
import bd.edu.seu.dynamicportfolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectInfoService {
    private final ProjectRepository projectRepository;

    public ProjectInfoService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public ProjectInfo create (ProjectInfo projectInfo)
    {
        return projectRepository.save(projectInfo);
    }
}
