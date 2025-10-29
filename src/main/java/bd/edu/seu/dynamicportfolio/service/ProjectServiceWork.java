package bd.edu.seu.dynamicportfolio.service;

import bd.edu.seu.dynamicportfolio.model.ProjectService;
import bd.edu.seu.dynamicportfolio.repository.ProjectServiceRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceWork {
    private final ProjectServiceRepository projectServiceRepository;

    public ProjectServiceWork(ProjectServiceRepository projectServiceRepository) {
        this.projectServiceRepository = projectServiceRepository;
    }

    public ProjectService create (ProjectService projectService)
    {
        return projectServiceRepository.save(projectService);
    }
}
