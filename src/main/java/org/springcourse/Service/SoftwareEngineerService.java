package org.springcourse.Service;


import org.springcourse.Models.SoftwareEngineer;
import org.springcourse.Repository.SoftwareEngineerRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {


    private final SoftwareEngineerRepo softwareEngineerRepo;
    public SoftwareEngineerService( SoftwareEngineerRepo softwareEngineerRepo){
        this.softwareEngineerRepo= softwareEngineerRepo;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers( ) {
        return softwareEngineerRepo.findAll();
    }


    public void  insertNewSoftwareEngineer(SoftwareEngineer softwareEngineer ){

        softwareEngineerRepo.save(softwareEngineer);

    }

    public SoftwareEngineer getSoftwareEngineerById( Integer Id) {
        return softwareEngineerRepo.findById(Id).orElseThrow(() -> new RuntimeException("Software Engineer not found with id: " + Id));
    }


}
