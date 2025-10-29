package bd.edu.seu.dynamicportfolio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProjectInfo {
    @Id
    private String ClientName;
    private String email;
    private String phone;
    private String projectName;
    private String description;
    private String budget;

    public ProjectInfo() {
    }

    public ProjectInfo(String clientName, String email, String phone, String projectName, String description, String budget) {
        ClientName = clientName;
        this.email = email;
        this.phone = phone;
        this.projectName = projectName;
        this.description = description;
        this.budget = budget;
    }

    public String getClientName() {
        return ClientName;
    }

    public void setClientName(String clientName) {
        ClientName = clientName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }
}
