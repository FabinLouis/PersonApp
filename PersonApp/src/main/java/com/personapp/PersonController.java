package com.personapp;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class PersonController {
    @Autowired
    private PersonDAO personDAO;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("person", new Person());
        return "form";
    }

    @PostMapping("/save")
    public String savePerson(@ModelAttribute("person") Person person,
                             @RequestParam("imageFile") MultipartFile imageFile,
                             HttpServletRequest request) {
        handleImageUpload(person, imageFile);

        // ✅ Build and print the <img> tag
        if (person.getImagePath() != null) {
            String imgTag = "<img src=\"" + request.getContextPath() +
                            "/uploads/" + person.getImagePath() +
                            "\" width=\"150\" height=\"150\" />";
            System.out.println("Generated IMG tag: " + imgTag);
        }

        personDAO.save(person);
        return "redirect:/viewAll";
    }

    @PostMapping("/update")
    public String updatePerson(@ModelAttribute("person") Person person,
                               @RequestParam("imageFile") MultipartFile imageFile,
                               HttpServletRequest request) {
        handleImageUpload(person, imageFile);

        // ✅ Build and print the <img> tag
        if (person.getImagePath() != null) {
            String imgTag = "<img src=\"" + request.getContextPath() +
                            "/uploads/" + person.getImagePath() +
                            "\" width=\"150\" height=\"150\" />";
            System.out.println("Generated IMG tag: " + imgTag);
        }

        personDAO.update(person);
        return "redirect:/viewAll";
    }

    @GetMapping("/viewAll")
    public String viewAllPersons(Model model) {
        List<Person> persons = personDAO.getAllPersons();
        model.addAttribute("persons", persons);
        return "viewAll";
    }

    @GetMapping("/editPerson")
    public String editPerson(@RequestParam("id") int id, Model model) {
        Person person = personDAO.getPersonById(id);
        model.addAttribute("person", person);
        System.out.println("Editing person with image path: " + person.getImagePath());
        return "editForm";
    }

    @GetMapping("/deletePerson")
    public String deletePerson(@RequestParam("id") int id) {
        personDAO.delete(id);
        return "redirect:/viewAll";
    }

    // 🔧 Helper method: only saves the file and sets filename
    private void handleImageUpload(Person person, MultipartFile imageFile) {
        if (!imageFile.isEmpty()) {
            try {
                // Absolute path to your upload folder
                String uploadDir = "C:/Users/User/eclipse-workspace/PersonApp/src/main/resources/uploads";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // Unique filename
                String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
                File saveFile = new File(dir, fileName);
                imageFile.transferTo(saveFile);

                // Save full path (for internal use)
                String fullPath = saveFile.getAbsolutePath();
                person.setImagePath(fullPath); // Save full path in DB

                System.out.println("Image saved to: " + fullPath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }



}
