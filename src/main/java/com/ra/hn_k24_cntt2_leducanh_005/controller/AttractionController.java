package com.ra.hn_k24_cntt2_leducanh_005.controller;


import com.ra.hn_k24_cntt2_leducanh_005.model.Attraction;
import com.ra.hn_k24_cntt2_leducanh_005.service.AttractionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/")
public class AttractionController {

    @Autowired
    private AttractionService attractionService;

    private final String UPLOAD_DIR = "C:/uploads/";

    @GetMapping
    public String list(@RequestParam(name = "search", required = false) String search, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("attractions", attractionService.search(search));
        } else {
            model.addAttribute("attractions", attractionService.findAll());
        }
        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("attraction", new Attraction());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("attraction") Attraction attraction, BindingResult result) throws IOException {
        if (result.hasErrors()) {
            return "form";
        }
        MultipartFile imageFile = attraction.getImageFile();
        if (imageFile != null && !imageFile.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
            File dest = new File(UPLOAD_DIR + fileName);
            if (!dest.getParentFile().exists()) {
                dest.getParentFile().mkdirs();
            }
            imageFile.transferTo(dest);
            attraction.setCoverImage(fileName);
        } else if (attraction.getId() != null) {
            Attraction existing = attractionService.findById(attraction.getId());
            attraction.setCoverImage(existing.getCoverImage());
        }
        attractionService.save(attraction);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("attraction", attractionService.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        attractionService.delete(id);
        return "redirect:/";
    }
}