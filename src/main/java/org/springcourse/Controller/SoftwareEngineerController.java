package org.springcourse.Controller;

import org.springcourse.Models.SoftwareEngineer;
import org.springcourse.Repository.SoftwareEngineerRepo;
import org.springcourse.Service.SoftwareEngineerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

@RestController
@RequestMapping("/api/software-engineers")
public class SoftwareEngineerController {
    private final SoftwareEngineerService softwareEngineerService;
    private final SoftwareEngineerRepo softwareEngineerRepo;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService,
                                      SoftwareEngineerRepo softwareEngineerRepo) {
        this.softwareEngineerService = softwareEngineerService;
        this.softwareEngineerRepo = softwareEngineerRepo;
    }


    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        var softwareEngineers  = softwareEngineerService.getAllSoftwareEngineers();

        return softwareEngineers;



    }


    @PostMapping
    @ResponseStatus(code = org.springframework.http.HttpStatus.CREATED)
    public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertNewSoftwareEngineer(softwareEngineer);
    }

    @GetMapping("/{id}")
    @ResponseStatus( code = org.springframework.http.HttpStatus.OK)
    public SoftwareEngineer getSoftwareEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }


}
