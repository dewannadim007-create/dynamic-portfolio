package bd.edu.seu.dynamicportfolio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProjectService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serviceType;
    private String technologyPreferences;
    private String serviceDuration;
    private String additionalInfo;

    public ProjectService() {
    }

    public ProjectService(String serviceType, String technologyPreferences, String serviceDuration, String additionalInfo) {
        this.serviceType = serviceType;
        this.technologyPreferences = technologyPreferences;
        this.serviceDuration = serviceDuration;
        this.additionalInfo = additionalInfo;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTechnologyPreferences() {
        return technologyPreferences;
    }

    public void setTechnologyPreferences(String technologyPreferences) {
        this.technologyPreferences = technologyPreferences;
    }

    public String getServiceDuration() {
        return serviceDuration;
    }

    public void setServiceDuration(String serviceDuration) {
        this.serviceDuration = serviceDuration;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }
}
