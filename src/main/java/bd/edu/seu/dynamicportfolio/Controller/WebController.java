package bd.edu.seu.dynamicportfolio.Controller;
import bd.edu.seu.dynamicportfolio.model.ProjectInfo;
import bd.edu.seu.dynamicportfolio.model.ProjectService;
import bd.edu.seu.dynamicportfolio.service.ProjectInfoService;
import bd.edu.seu.dynamicportfolio.service.ProjectServiceWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class WebController {
@Autowired
    private final ProjectServiceWork projectServiceWork;
    private final ProjectInfoService projectInfoService;

    public WebController(ProjectServiceWork projectServiceWork, ProjectInfoService projectInfoService) {
        this.projectServiceWork = projectServiceWork;
        this.projectInfoService = projectInfoService;
    }


    @GetMapping("/")
    public String home()
    {
        return "home";
    }

    @GetMapping("portfolio")
    public String portfolio()
    {
        return "portfolio";
    }

    @GetMapping("success")
    public String success()
    {
        return "success";
    }

    @GetMapping("/projectInfo")
    public String projectInfo(Model model)
    {
        model.addAttribute("projectInfo",new ProjectInfo());
        return "projectInfo";}

    @GetMapping("/projectService")
    public String projectService() { return "projectService";}


    @PostMapping("/submit-contact")
    public String submitContact(@RequestParam String captcha, Model model) {
        try {
            if (Integer.parseInt(captcha) == 5) { // Validate CAPTCHA
                return "redirect:/success"; // Redirect if correct
            }
        } catch (NumberFormatException e) {
            model.addAttribute("captchaError", "Invalid CAPTCHA. Please enter a number.");
            return "portfolio"; // Return to form with error
        }

        model.addAttribute("captchaError", "Wrong CAPTCHA. Please try again.");
        return "portfolio"; // Return to form with error
    }

    @PostMapping("/submit-projectInfo")
    public String submitProjectInfo(@ModelAttribute ProjectInfo projectInfo)
    {

        projectInfoService.create(projectInfo);
        return "redirect:/projectService";
    }
    @PostMapping("/submit-projectService")
    public String submitProjectService(@ModelAttribute ProjectService projectService) {
        projectServiceWork.create(projectService);
        return "redirect:/success";
    }

    @PostMapping("/go-portfolio")
    public String goToPortfolio()
    {
        return "redirect:/portfolio";
    }

    @PostMapping("/go-success")
    public String goToSuccess()
    {
        return "redirect:/success";
    }

    @PostMapping("/go-home")
    public String goToHome()
    {
        return "redirect:/";
    }

}
