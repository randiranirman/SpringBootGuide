package org.springcourse.Repository;

import org.springcourse.Models.SoftwareEngineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface SoftwareEngineerRepo extends JpaRepository<SoftwareEngineer,Integer>{


}
