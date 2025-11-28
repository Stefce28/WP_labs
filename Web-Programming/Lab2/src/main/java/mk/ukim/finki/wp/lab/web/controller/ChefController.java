package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.service.ChefServiceImpl;
import mk.ukim.finki.wp.lab.service.DishServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chefs")
public class ChefController {

    private final ChefServiceImpl chefService;

    public ChefController(ChefServiceImpl chefService, DishServiceImpl dishService) {
        this.chefService = chefService;

    }


    @GetMapping
    public String listChefs(Model model) {
        model.addAttribute("chefs", chefService.listChefs());
        return "chef/list";
    }

    @GetMapping("/create")
    public String createChefForm(Model model) {
        model.addAttribute("chef", new Chef());
        return "chef/create";
    }

    @PostMapping("/create")
    public String createChef(@ModelAttribute Chef chef) {
        chefService.create(chef.getFirstName(), chef.getLastName(), chef.getBio());
        return "redirect:/chefs";
    }

    @GetMapping("/edit/{id}")
    public String editChefForm(@PathVariable Long id, Model model) {
        Chef chef = chefService.findById(id);
        if (chef != null) {
            model.addAttribute("chef", chef);
            return "chef/edit";
        }
        return "redirect:/chefs";
    }

    @PostMapping("/edit/{id}")
    public String updateChef(@PathVariable Long id, @ModelAttribute Chef chef) {
        chefService.update(id, chef.getFirstName(), chef.getLastName(), chef.getBio());
        return "redirect:/chefs";
    }

    @GetMapping("/delete/{id}")
    public String deleteChef(@PathVariable Long id) {
        chefService.deleteChefById(id);
        return "redirect:/chefs";
    }
}



