package com.ra.controller;

import com.ra.model.dto.FlightToCreate;
import com.ra.model.dto.FlightToUpdate;
import com.ra.model.entity.Flight;
import com.ra.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping
    public String listFlights(Model model,
                              @RequestParam(name = "page",defaultValue = "1")int page,
                              @RequestParam(name = "size",defaultValue = "5")int size,
                              @RequestParam(name = "searchName",defaultValue = "")String searchName) {
        int offset = page - 1;
        List<Flight> flights = flightService.getFlights(offset,size,searchName);
        long totalPages = flightService.countFlights(searchName);
        List<Integer> pages = new ArrayList<>();
        for(int i = 1; i <= totalPages; i++){
            pages.add(i);
        }

        model.addAttribute("flights",flights);
        model.addAttribute("pages",pages);
        model.addAttribute("searchName",searchName);
        model.addAttribute("page",page);
        return "flights";
    }

    @GetMapping("/add")
    public String addFlight(Model model){
        model.addAttribute("flightToCreate",new FlightToCreate());
        return "addFlight";
    }

    @PostMapping("/add")
    public String addFlight(@Valid @ModelAttribute FlightToCreate flightToCreate,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("flight",flightToCreate);
            redirectAttributes.addFlashAttribute("message","hay nhap theo dung yeu cau");
            return "addFlight";
        }

        boolean result = flightService.addFlight(flightToCreate);

        if(result){
            model.addAttribute("message","them thanh cong");
            return "redirect:/flights";
        }

        redirectAttributes.addFlashAttribute("flight",flightToCreate);
        redirectAttributes.addFlashAttribute("message","them that bai");
        return "addFlight";
    }

    @GetMapping("/edit/{id}")
    public String editFlight(Model model,
                             @PathVariable("id")long id){
        FlightToUpdate flight = flightService.findById(id);
        model.addAttribute("flight",flight);
        model.addAttribute("flightId",id);
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String editFlight(@Valid @ModelAttribute FlightToUpdate flightToUpdate,
                             @PathVariable("id") long id,
                             BindingResult bindingResult, Model model,
                             RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("flight",flightToUpdate);
            redirectAttributes.addFlashAttribute("flightId",id);
            redirectAttributes.addFlashAttribute("message","hay nhap theo dung yeu cau");
            return "redirect:/edit";
        }

        boolean result = flightService.updateFlight(flightToUpdate);

        if(result){
            model.addAttribute("message","them thanh cong");
            return "redirect:/flights";
        }

        redirectAttributes.addFlashAttribute("flight",flightToUpdate);
        redirectAttributes.addFlashAttribute("message","sua that bai");
        redirectAttributes.addFlashAttribute("flightId",id);
        return "redirect:/edit";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id")long id,
                         RedirectAttributes redirectAttributes){
        boolean rs = flightService.delete(id);
        if(rs){
            redirectAttributes.addFlashAttribute("message","xoa thanh cong");
            return "redirect:/flights";
        }

        redirectAttributes.addFlashAttribute("message","delete failed");
        return "redirect:/flights";
    }
}
